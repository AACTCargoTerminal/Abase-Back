package com.aact.infraservice.service.impl;

import com.aact.common.*;
import com.aact.infraservice.dto.GearDTO;
import com.aact.common.repo.GearRepo;
import com.aact.infraservice.service.GearService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class GearServiceImpl extends ServiceBase implements GearService {

    // 정기 일괄 신청 양식 : GEAR 시트 (1행 품목 이름 / 2행 숨김 : 부서 · 양식 표시 · 품목 코드 / 3행부터 사람), SIZE 시트(숨김) → 칸마다 사이즈 드롭다운
    private static final String REGULAR_SHEET = "GEAR";
    private static final String SIZE_SHEET = "SIZE";
    private static final String DONE_SHEET = "신청완료";   // 이번 회차 이미 신청한 사람 (보기만)
    private static final String REGULAR_MARK = "GEAR_REGULAR";
    private static final int ITEM_COL = 2;   // 0 사번, 1 이름, 2~ 품목
    private static final int USER_ROW = 2;   // 0 품목 이름, 1 품목 코드(숨김), 2~ 사람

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
            // [{itemCode, sizeCode, qty}, ...] → '품목:사이즈:수량,...' (수량은 교체만 씀, 없으면 1)
            // 사이즈 빈 값 → 프로시저에서 '사이즈를 선택하지 않은 품목이 있습니다.'
            String itemList = dto.itemArray().stream()
                    .map(r -> r.itemCode() + ":" + (r.sizeCode() == null ? "" : r.sizeCode()) + ":" + (r.qty() == null ? "" : r.qty()))
                    .collect(Collectors.joining(","));

            // 동의서 : 신규 서명 확인은 프로시저 (신규 · 정기는 프로시저가 정함), 엑셀은 다운로드 때 TCM_USER_SIGN 서명
            DbDto dbRet = repo.setGearApplyM010_010(dto.applyType(), dto.issueSeasonCode(), dto.replaceReason(), itemList,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setGearApplyM010_010", dbRet.getErrMsg());
            }

            // O_GEAR_APPLY_SID 는 OUT 변수라 retObj 로 넘김 → 화면이 이어서 _011 방문 예약에 씀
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

    // 없는 칸은 "" (프로시저 컴파일 전 등)
    private String str(Map<String, Object> row, String key) {
        return Util.getStrChk(row.get(key));
    }

    private String cell(DataFormatter fmt, Row row, int col) {
        return fmt.formatCellValue(row.getCell(col)).trim();
    }

    // 정기 일괄 신청 양식 (팀장 · 부팀장 · 담당자, 우리 팀 사람 + 품목 칸, 지난 사이즈 채움)
    @Override
    public ResponseDTO<?> getGearApplyL010_002(String deptCode) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();
        String type = "getGearApplyL010_002";

        return execute(repo, () -> {
            // 권한 · 부서 사람 · 품목 · 사이즈 (판단은 프로시저, 부서 규칙은 CHECK 와 같은 함수)
            DbDto dbRet = repo.getGearApplyL010_002(deptCode,
                    info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException(type, dbRet.getErrMsg());
            }

            List<Map<String, Object>> rows = dbRet.getResult().get(0);
            List<Map<String, Object>> items = dbRet.getResult().get(1);
            List<Map<String, Object>> sizes = dbRet.getResult().get(2);
            List<Map<String, Object>> appliedRows = dbRet.getResult().get(3);
            if (items.isEmpty()) throw new BizException(type, "이 부서는 정기 지급 품목이 없습니다.");
            if (rows.isEmpty()) throw new BizException(type, "부서에 사람이 없습니다.");
            // 이미 신청한 사람 : 사번 → [이름, 신청번호, 상태] / 사번:품목 → 신청 사이즈 이름
            Map<String, String[]> applied = new LinkedHashMap<>();
            Map<String, String> appliedSize = new HashMap<>();
            // 이름 (신규) · 순서 · 이미 신청한 사람 빼기 · (신규) 칸 비우기는 프로시저, 여기는 엑셀만
            Set<String> newUsers = new HashSet<>();   // 노랑 칠할 사번
            appliedRows.forEach(r -> {
                if ("Y".equals(str(r, "NEW_FLAG"))) newUsers.add(str(r, "USER_ID"));
                applied.putIfAbsent(str(r, "USER_ID"), new String[]{str(r, "USER_NAME"), str(r, "APPLY_NO"), str(r, "APPLY_STATUS_NAME")});
                appliedSize.put(str(r, "USER_ID") + ":" + str(r, "ITEM_CODE"), str(r, "SIZE_NAME"));
            });

            // 사번 → 이름 (순서 유지) / 사번:품목 → 지난 사이즈 이름
            Map<String, String> users = new LinkedHashMap<>();
            Map<String, String> lastSize = new HashMap<>();
            rows.forEach(r -> {
                users.put(str(r, "USER_ID"), str(r, "USER_NAME"));
                if ("Y".equals(str(r, "NEW_FLAG"))) newUsers.add(str(r, "USER_ID"));
                lastSize.put(str(r, "USER_ID") + ":" + str(r, "ITEM_CODE"), str(r, "SIZE_NAME"));
            });

            byte[] excel = makeRegularExcel(type, deptCode, items, sizes, users, lastSize, newUsers, applied, appliedSize);
            // 파일명 GEAR_REGULAR_부서코드.xlsx (file 은 base64 로 나감)
            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg("양식 다운완료")
                    .data(Map.of("fileName", "GEAR_REGULAR_" + deptCode + ".xlsx", "file", excel)).build();
        });
    }

    private byte[] makeRegularExcel(String type, String deptCode, List<Map<String, Object>> items, List<Map<String, Object>> sizes,
                                    Map<String, String> users, Map<String, String> lastSize, Set<String> newUsers,
                                    Map<String, String[]> applied, Map<String, String> appliedSize) {
        try (XSSFWorkbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            XSSFSheet sheet = wb.createSheet(REGULAR_SHEET);
            XSSFSheet sizeSheet = wb.createSheet(SIZE_SHEET);
            wb.setSheetHidden(1, true);

            CellStyle head = wb.createCellStyle();
            Font bold = wb.createFont();
            bold.setBold(true);
            head.setFont(bold);
            head.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            head.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            head.setAlignment(HorizontalAlignment.CENTER);

            // 신규 대상 이름 · (신규) 칸 : 노란 바탕
            CellStyle newMark = wb.createCellStyle();
            newMark.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
            newMark.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            CellStyle newHead = wb.createCellStyle();
            newHead.cloneStyleFrom(head);
            newHead.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());

            // 1행 이름 / 2행(숨김) 코드
            Row nameRow = sheet.createRow(0);
            Row codeRow = sheet.createRow(1);
            codeRow.setZeroHeight(true);
            headCell(nameRow, 0, "사번", head);
            headCell(nameRow, 1, "이름", head);
            codeRow.createCell(0).setCellValue(deptCode);
            codeRow.createCell(1).setCellValue(REGULAR_MARK);
            sheet.setColumnWidth(0, 14 * 256);
            sheet.setColumnWidth(1, 14 * 256);

            DataValidationHelper dv = sheet.getDataValidationHelper();
            int lastRow = USER_ROW + users.size() + 200;  // 사람 추가해도 드롭다운 되게 여유
            for (int i = 0; i < items.size(); i++) {
                int col = ITEM_COL + i;
                String sizeType = str(items.get(i), "SIZE_TYPE");
                headCell(nameRow, col, str(items.get(i), "ITEM_NAME"), "Y".equals(str(items.get(i), "NEW_ITEM")) ? newHead : head);
                codeRow.createCell(col).setCellValue(str(items.get(i), "ITEM_CODE"));
                sheet.setColumnWidth(col, 16 * 256);

                // SIZE 시트 i 열 = 이 품목 사이즈 이름들 → 드롭다운
                List<String> names = sizes.stream().filter(s -> str(s, "SIZE_TYPE").equals(sizeType)).map(s -> str(s, "SIZE_NAME")).toList();
                if (names.isEmpty()) continue;
                for (int s = 0; s < names.size(); s++) {
                    Row r = sizeSheet.getRow(s) == null ? sizeSheet.createRow(s) : sizeSheet.getRow(s);
                    r.createCell(i).setCellValue(names.get(s));
                }
                String c = CellReference.convertNumToColString(i);
                DataValidation v = dv.createValidation(dv.createFormulaListConstraint(SIZE_SHEET + "!$" + c + "$1:$" + c + "$" + names.size()),
                        new CellRangeAddressList(USER_ROW, lastRow, col, col));
                v.setShowErrorBox(true);
                v.createErrorBox("사이즈", "목록에 있는 사이즈를 고르세요.");
                sheet.addValidationData(v);
            }

            // 3행부터 사람 + 지난 사이즈
            int u = USER_ROW;
            for (Map.Entry<String, String> user : users.entrySet()) {
                Row row = sheet.createRow(u++);
                boolean isNew = newUsers.contains(user.getKey());
                row.createCell(0).setCellValue(user.getKey());
                row.createCell(1).setCellValue(user.getValue());
                for (int i = 0; i < items.size(); i++) {
                    row.createCell(ITEM_COL + i).setCellValue(lastSize.getOrDefault(user.getKey() + ":" + str(items.get(i), "ITEM_CODE"), ""));
                }
                if (isNew) row.getCell(1).setCellStyle(newMark);   // 신규 대상 이름 칸만 노랑
            }
            sheet.createFreezePane(ITEM_COL, USER_ROW);

            // 신청완료 시트 (보기만, 업로드 때 안 읽음) : 사번 / 이름 / 신청번호 / 상태 / 품목별 신청 사이즈
            XSSFSheet doneSheet = wb.createSheet(DONE_SHEET);
            Row doneHead = doneSheet.createRow(0);
            String[] doneCols = {"사번", "이름", "신청번호", "상태"};
            for (int c = 0; c < doneCols.length; c++) {
                headCell(doneHead, c, doneCols[c], head);
                doneSheet.setColumnWidth(c, (c == 2 ? 20 : 14) * 256);
            }
            for (int i = 0; i < items.size(); i++) {
                headCell(doneHead, doneCols.length + i, str(items.get(i), "ITEM_NAME"), head);
                doneSheet.setColumnWidth(doneCols.length + i, 16 * 256);
            }
            int d = 1;
            for (Map.Entry<String, String[]> a : applied.entrySet()) {
                Row row = doneSheet.createRow(d++);
                row.createCell(0).setCellValue(a.getKey());
                for (int c = 0; c < a.getValue().length; c++) row.createCell(c + 1).setCellValue(a.getValue()[c]);
                if (newUsers.contains(a.getKey())) row.getCell(1).setCellStyle(newMark);
                for (int i = 0; i < items.size(); i++) {
                    row.createCell(doneCols.length + i).setCellValue(appliedSize.getOrDefault(a.getKey() + ":" + str(items.get(i), "ITEM_CODE"), ""));
                }
            }
            doneSheet.createFreezePane(2, 1);

            wb.write(bos);
            return bos.toByteArray();
        } catch (IOException ex) {
            throw new BizException(type, ex.getMessage());
        }
    }

    private void headCell(Row row, int col, String value, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(value);
        cell.setCellStyle(style);
    }

    // 정기 일괄 신청 : 양식 한 줄 = 한 사람, 그 사람 사번으로 신청 저장(_010) 호출 → 한 줄이라도 틀리면 전체 취소
    @Override
    public ResponseDTO<?> setGearApplyM010_013(GearDTO.RegularUploadDTO dto) {
        ClsUserInfo info = UserContext.get();
        GearRepo repo = new GearRepo();
        String type = "setGearApplyM010_013";

        return execute(repo, () -> {
            int count = 0;
            DataFormatter fmt = new DataFormatter();
            try (XSSFWorkbook wb = new XSSFWorkbook(new ByteArrayInputStream(Base64.getDecoder().decode(dto.file())))) {
                XSSFSheet sheet = wb.getSheet(REGULAR_SHEET);
                Row codeRow = sheet == null ? null : sheet.getRow(1);
                if (codeRow == null || !REGULAR_MARK.equals(cell(fmt, codeRow, 1))) {
                    throw new BizException(type, "정기 신청 양식이 아닙니다. 양식을 다시 받아 주세요.");
                }

                String deptCode = cell(fmt, codeRow, 0);

                for (int r = USER_ROW; r <= sheet.getLastRowNum(); r++) {
                    Row row = sheet.getRow(r);
                    String userId = row == null ? "" : cell(fmt, row, 0);
                    if (userId.isEmpty()) continue;
                    String who = (r + 1) + "행 " + cell(fmt, row, 1) + " : ";

                    // '품목:사이즈이름' (사이즈 코드 변환 · 권한 · 부서 · 신규 확인은 프로시저)
                    List<String> itemList = new ArrayList<>();
                    for (int c = ITEM_COL; c < codeRow.getLastCellNum(); c++) {
                        String name = cell(fmt, row, c);
                        if (!name.isEmpty()) itemList.add(cell(fmt, codeRow, c) + ":" + name);
                    }

                    DbDto dbRet = repo.setGearApplyM010_013(deptCode, userId, String.join(",", itemList),
                            info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
                    if(dbRet.getErrFlag().equals("Y")){
                        throw new BizException(type, who + dbRet.getErrMsg());
                    }
                    count++;
                }
            } catch (IOException | IllegalArgumentException ex) {
                throw new BizException(type, "엑셀 파일을 읽을 수 없습니다.");
            }
            if (count == 0) throw new BizException(type, "신청할 사람이 없습니다.");

            return ResponseDTO.<Map<String, Object>>builder().errFlag("N").errMsg(count + "명 정기 신청 완료")
                    .data(Map.of("count", count)).build();
        });
    }

    // 신청 사이즈 변경 : [{itemCode, sizeCode}] → '품목:사이즈코드,...' (지급 전 · 정기 마감일 · 신규 · 교체 방문 예약 전 확인은 프로시저)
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
}