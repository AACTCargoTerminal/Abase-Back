package com.aact.common.dbBean;

import com.zaxxer.hikari.HikariDataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.Environment;
import org.springframework.core.env.PropertySource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class MultiDataSourceConfig {
    private final Environment env;
    @Bean("multiDataSource")
    public Map<String, DataSource> multiDataSource() {
        Map<String,DataSource> map = new LinkedHashMap<>();

        Map<String, Map<String, String>> result = getEnv();

        for(Map.Entry<String,Map<String, String>> row : result.entrySet()){
            String key = row.getKey();
            Map<String,String> value = row.getValue();
            String url = value.get("url");
            String username = value.get("username");
            String password = value.get("password");
            String driver = value.get("driver");
            String testSql = value.get("test");

            DataSource tmp = createDataSource(key,url,username,password,driver,testSql);
            map.put(key,tmp);

        }

        if(map.isEmpty()){
            throw new IllegalStateException("사용할 DB가 없습니다.");
        }

        return map;
    }

    @Bean("mainSelect")
    public String mainSelect(){
        String ret = env.getProperty("db.default");
        if(ret ==null||ret.isBlank()){
            log.error("디폴트 DB가 없습니다.");
            throw new IllegalStateException("디폴트 DB가 없습니다.");
        }
        return ret;
    }

    private Map<String,Map<String,String>> getEnv(){
        Map<String, Map<String, String>> result = new LinkedHashMap<>();
        if (env instanceof ConfigurableEnvironment configEnv) {

            for (PropertySource<?> source : configEnv.getPropertySources()) {

                if (source instanceof EnumerablePropertySource<?> eps) {

                    for (String key : eps.getPropertyNames()) {

                        if (!key.startsWith("db.")) {
                            continue;
                        }
                        if(key.equals("db.default")){
                            continue;
                        }

                        String[] parts = key.split("\\.");

                        if (parts.length != 3) {
                            throw new IllegalStateException(key+" 해당 키는 알수없는 키입니다.");
                        }

                        String dbName = parts[1];    // infra
                        String property = parts[2];  // url, username, password, driver
                        String value = env.getProperty(key);

                        result.computeIfAbsent(
                                dbName, k -> new LinkedHashMap<>()
                        ).put(property, value);

                    }
                }
            }
        }

        return result;
    }
    private DataSource createDataSource(
            String name,
            String url,
            String username,
            String password,
            String driver,
            String testQuery
    ) {

        if (url == null || url.isBlank()) {
            log.info("{} DB 미사용: url 없음", name);
            return null;
        }

        if (username == null || username.isBlank()) {
            throw new IllegalStateException(name + " DB username 설정이 없습니다.");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(name + " DB password 설정이 없습니다.");
        }

        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        ds.setDriverClassName(driver);
        ds.setConnectionTestQuery(testQuery);

        ds.setMaximumPoolSize(10);
        ds.setMinimumIdle(0);
        ds.setIdleTimeout(600000);
        ds.setMaxLifetime(1800000);
        ds.setKeepaliveTime(300000);
        ds.setConnectionTimeout(5000);
        ds.setValidationTimeout(5000);
        ds.setLeakDetectionThreshold(60000);


        try (Connection con = ds.getConnection()) {
            log.info("{} DB 정상 기동", name);
        } catch (SQLException e) {
            ds.close();
            throw new IllegalStateException(name + " DB 연결 실패. url=" + url, e);
        }

        return ds;
    }
}
