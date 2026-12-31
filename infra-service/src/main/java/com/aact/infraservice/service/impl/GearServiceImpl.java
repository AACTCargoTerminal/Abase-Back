package com.aact.infraservice.service.impl;

import com.aact.common.*;
import com.aact.infraservice.dto.GearDTO;
import com.aact.common.repo.GearRepo;
import com.aact.infraservice.service.GearService;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class GearServiceImpl extends ServiceBase implements GearService {

    // 정기 일괄 신청 양식
    private static final String REGULAR_SHEET = "GEAR";
    private static final String SIZE_SHEET = "SIZE";
    private static final String DONE_SHEET = "신청완료";   // 이미 신청한 사람
    private static final String REGULAR_MARK = "GEAR_REGULAR";
    private static final int ITEM_COL = 2;   // 품목 시작 열 (0 사번, 1 이름, 2~ 품목)
    private static final int USER_ROW = 2;   // 사람 시작 행 (0 품목 이름, 1 품목 코드(숨김) 2~ 사람)
    private static final int NEW_COLOR = 0xFFF9DB;   // 신규 대상 노랑

    @Override
    public ResponseDTO<?> getGearApplyL010_001(String issueBaseYear, String issueSeasonCode, String applyStatus) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyL010_001(issueBaseYear, issueSeasonCode, applyStatus,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyL010_001", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    // 정기 일괄 신청 양식 받기
    @Override
    public ResponseDTO<?> getGearApplyL010_002(String deptCode) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyL010_002(deptCode,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyL010_002", dbRet.getErrMsg());
            }

            // 0 사람 / 1 품목 / 2 사이즈 / 3 이미 신청
            Map<Integer, List<Map<String, Object>>> ret = dbRet.getResult();
            byte[] excel = Excel.write("getGearApplyL010_002",
                    wb -> makeRegular(wb, deptCode, ret.get(0), ret.get(1), ret.get(2), ret.get(3)));
            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg("양식 다운완료")
                    .data(Map.of("fileName", "GEAR_REGULAR_" + deptCode + ".xlsx", "file", excel)).build();
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_001(String applyType, String issueSeasonCode) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_001(applyType, issueSeasonCode,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_001", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_002() {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_002(info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_002", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_003(BigDecimal gearApplySid) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_003(gearApplySid,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_003", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_004(String issueSeasonCode) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_004(issueSeasonCode,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_004", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_005() {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_005(info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_005", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearApplyM010_006() {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearApplyM010_006(info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearApplyM010_006", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> setGearApplyM010_010(GearDTO.ApplySaveDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            if (dto.itemArray() == null || dto.itemArray().isEmpty()) {
                throw new BizException("setGearApplyM010_010", "신청 품목이 없습니다.");
            }
            // 품목:사이즈:수량
            String itemList = dto.itemArray().stream()
                    .map(r -> r.itemCode() + ":" + (r.sizeCode() == null ? "" : r.sizeCode()) + ":" + (r.qty() == null ? "" : r.qty()))
                    .collect(Collectors.joining(","));

            DbDto dbRet = repo.setGearApplyM010_010(dto.applyType(), dto.issueSeasonCode(), dto.replaceReason(), itemList,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearApplyM010_010", dbRet.getErrMsg());
            }

            // 신청 SID 반환
            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg(dbRet.getErrMsg())
                    .data(dbRet.getRetObj()).build();
        });
    }

    @Override
    public ResponseDTO<?> setGearApplyM010_011(GearDTO.PickupSaveDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setGearApplyM010_011(dto.gearApplySid(), dto.pickupDate(), dto.pickupTime(),
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearApplyM010_011", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> setGearApplyM010_012(BigDecimal gearApplySid) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setGearApplyM010_012(gearApplySid,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearApplyM010_012", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    // 정기 일괄 신청 (한 줄이라도 오류면 전체 취소)
    @Override
    public ResponseDTO<?> setGearApplyM010_013(GearDTO.RegularUploadDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            List<List<String>> rows = Excel.readRows("setGearApplyM010_013", dto.file(), REGULAR_SHEET);
            List<String> codes = rows.size() > 1 ? rows.get(1) : List.of();   // 부서 / 표시:연도:회차 / 품목 코드
            String[] mark = codes.size() > 1 ? codes.get(1).split(":") : new String[0];
            if (mark.length != 3 || !REGULAR_MARK.equals(mark[0])) {
                throw new BizException("setGearApplyM010_013", "정기 신청 양식이 아닙니다. 양식을 다시 받아 주세요.");
            }

            int count = 0;
            for (int r = USER_ROW; r < rows.size(); r++) {
                List<String> row = rows.get(r);
                if (row.isEmpty() || row.get(0).isEmpty()) continue;   // 사번 없으면 건너뜀
                // 품목:사이즈이름
                String itemList = IntStream.range(ITEM_COL, Math.min(row.size(), codes.size()))
                        .filter(c -> !row.get(c).isEmpty())
                        .mapToObj(c -> codes.get(c) + ":" + row.get(c))
                        .collect(Collectors.joining(","));

                DbDto dbRet = repo.setGearApplyM010_013(codes.get(0), mark[1], mark[2], row.get(0), itemList,
                        info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
                if(dbRet.getErrFlag().equals("Y")){
                    String userName = row.size() > 1 ? row.get(1) : "";
                    throw new BizException("setGearApplyM010_013", (r + 1) + "행 " + userName + " : " + dbRet.getErrMsg());
                }
                count++;
            }
            if (count == 0) throw new BizException("setGearApplyM010_013", "신청할 사람이 없습니다.");

            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg(count + "명 정기 신청 완료")
                    .data(Map.of("count", count)).build();
        });
    }

    // 신청 사이즈 변경
    @Override
    public ResponseDTO<?> setGearApplyM010_014(GearDTO.SizeChangeDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            if (dto.itemArray() == null || dto.itemArray().isEmpty()) {
                throw new BizException("setGearApplyM010_014", "변경할 품목이 없습니다.");
            }
            String itemList = dto.itemArray().stream()
                    .map(r -> r.itemCode() + ":" + (r.sizeCode() == null ? "" : r.sizeCode()))
                    .collect(Collectors.joining(","));

            DbDto dbRet = repo.setGearApplyM010_014(dto.gearApplySid(), itemList,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearApplyM010_014", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearDeductM010_001(String targetUserId) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearDeductM010_001(targetUserId,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearDeductM010_001", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> getGearDeductM010_002() {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.getGearDeductM010_002(info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("getGearDeductM010_002", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    @Override
    public ResponseDTO<?> setGearDeductM010_010(GearDTO.ReturnSaveDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            if (dto.itemArray() == null || dto.itemArray().isEmpty()) {
                throw new BizException("setGearDeductM010_010", "반납할 품목이 없습니다.");
            }
            // 품목:사이즈:반납 수량:택 수량
            String returnList = dto.itemArray().stream()
                    .map(r -> r.itemCode() + ":" + r.sizeCode() + ":" + (r.returnQty() == null ? 0 : r.returnQty()) + ":" + (r.tagQty() == null ? 0 : r.tagQty()))
                    .collect(Collectors.joining(","));

            DbDto dbRet = repo.setGearDeductM010_010(dto.targetUserId(), dto.visitDate(), dto.visitTime(), returnList,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearDeductM010_010", dbRet.getErrMsg());
            }

            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg(dbRet.getErrMsg())
                    .data(dbRet.getRetObj()).build();
        });
    }

    @Override
    public ResponseDTO<?> setGearDeductM010_012(GearDTO.ReturnCancelDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setGearDeductM010_012(dto.gearApplySid(), dto.reason(),
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearDeductM010_012", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    // 정기 양식 채우기
    private static void makeRegular(XSSFWorkbook wb, String deptCode, List<Map<String, Object>> rows, List<Map<String, Object>> items,
                                    List<Map<String, Object>> sizes, List<Map<String, Object>> appliedRows) {
        Set<String> newUsers = Stream.concat(rows.stream(), appliedRows.stream())
                .filter(r -> "Y".equals(str(r, "NEW_FLAG"))).map(r -> str(r, "USER_ID")).collect(Collectors.toSet());

        // 신청 시트
        List<Map<String, Object>> sheetItems = regularItems(items, rows, newUsers);
        String mark = REGULAR_MARK + ":" + str(items.get(0), "ISSUE_BASE_YEAR") + ":" + str(items.get(0), "ISSUE_SEASON_CODE");
        List<String> codes = new ArrayList<>(List.of(Util.getStrChk(deptCode), mark));
        sheetItems.forEach(i -> codes.add(str(i, "ITEM_CODE")));
        XSSFSheet sheet = addUserSheet(wb, REGULAR_SHEET, List.of("사번", "이름"), List.of("USER_ID", "USER_NAME"), codes, rows, sheetItems, newUsers);
        sheet.getRow(1).setZeroHeight(true);
        Excel.setWidths(sheet, 14, 14);
        sheet.createFreezePane(ITEM_COL, USER_ROW);

        // 사이즈 드롭다운
        XSSFSheet sizeSheet = wb.createSheet(SIZE_SHEET);
        wb.setSheetHidden(wb.getSheetIndex(sizeSheet), true);
        for (int i = 0; i < sheetItems.size(); i++) {
            String sizeType = str(sheetItems.get(i), "SIZE_TYPE");
            List<String> names = sizes.stream().filter(s -> str(s, "SIZE_TYPE").equals(sizeType)).map(s -> str(s, "SIZE_NAME")).toList();
            Excel.dropDown(sheet, ITEM_COL + i, USER_ROW, sheet.getLastRowNum(), sizeSheet, i, names, "사이즈", "목록에 있는 사이즈를 고르세요.");
        }

        // 신청완료 시트
        XSSFSheet doneSheet = addUserSheet(wb, DONE_SHEET, List.of("사번", "이름", "신청번호", "상태"), List.of("USER_ID", "USER_NAME", "APPLY_NO", "APPLY_STATUS_NAME"),
                List.of(), appliedRows, regularItems(items, appliedRows, newUsers), newUsers);
        Excel.setWidths(doneSheet, 14, 14, 20, 14);
        doneSheet.createFreezePane(2, 1);
    }

    // 사람별 시트
    private static XSSFSheet addUserSheet(XSSFWorkbook wb, String name, List<String> titles, List<String> keys, List<String> codes,
                                          List<Map<String, Object>> rows, List<Map<String, Object>> items, Set<String> newUsers) {
        List<String> heads = new ArrayList<>(titles);
        items.forEach(i -> heads.add(str(i, "ITEM_NAME")));

        Map<String, List<String>> users = new LinkedHashMap<>();   // 사번 → 앞 칸
        Map<String, String> sizeMap = new HashMap<>();             // 사번:품목 → 사이즈
        rows.forEach(r -> {
            users.putIfAbsent(str(r, "USER_ID"), keys.stream().map(k -> str(r, k)).toList());
            sizeMap.put(str(r, "USER_ID") + ":" + str(r, "ITEM_CODE"), str(r, "SIZE_NAME"));
        });

        List<List<String>> lines = new ArrayList<>();
        if (!codes.isEmpty()) lines.add(codes);
        int firstRow = lines.size() + 1;
        users.forEach((userId, cells) -> {
            List<String> line = new ArrayList<>(cells);
            items.forEach(i -> line.add(sizeMap.getOrDefault(userId + ":" + str(i, "ITEM_CODE"), "")));
            lines.add(line);
        });

        XSSFSheet sheet = Excel.addSheet(wb, name, heads, lines);
        CellStyle newMark = Excel.fillStyle(wb, NEW_COLOR);
        int r = firstRow;
        for (String userId : users.keySet()) {
            if (newUsers.contains(userId)) sheet.getRow(r).getCell(1).setCellStyle(newMark);
            r++;
        }
        return sheet;
    }

    // 신규 대상 없으면 신규 품목 제외
    private static List<Map<String, Object>> regularItems(List<Map<String, Object>> items, List<Map<String, Object>> rows, Set<String> newUsers) {
        if (rows.stream().anyMatch(r -> newUsers.contains(str(r, "USER_ID")))) return items;
        List<Map<String, Object>> regular = items.stream().filter(r -> !"Y".equals(str(r, "NEW_ITEM"))).toList();
        return regular.isEmpty() ? items : regular;
    }

    // NULL → 빈 문자열
    private static String str(Map<String, Object> row, String key) {
        return Util.getStrChk(row.get(key));
    }
}