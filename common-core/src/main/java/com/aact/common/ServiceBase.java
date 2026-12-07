package com.aact.common;

import java.util.function.Supplier;

public abstract class ServiceBase {

    protected <T> T execute(Supplier<T> action) {
        try {

            T result = action.get();

            return result;

        } catch (Exception e) {

            throw e;
        }
    }

    protected <T> T execute(BizBase repo, Supplier<T> action) {
        try {
            repo.beginTrans();

            T result = action.get();

            repo.commit();
            return result;

        } catch (Exception e) {

            repo.rollback();
            throw e;
        } finally {
            repo.close();
        }
    }

    protected <T> T execute(BizBase repo, String sourcType, Supplier<T> action) {
        try {
            repo.beginTrans(sourcType);

            T result = action.get();

            repo.commit();
            return result;

        } catch (Exception e) {
            repo.rollback();
            throw e;
        } finally {
            repo.close();
        }
    }
}
