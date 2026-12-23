package com.aact.authservice.controller;


import com.aact.authservice.dto.InfraUser;
import com.aact.authservice.dto.LoginReq;
import com.aact.authservice.dto.SetUserDTO;
import com.aact.authservice.service.UserSevice;
import com.aact.common.ResponseDTO;
import com.aact.common.SysException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("user")
@Validated
@RequiredArgsConstructor
public class UserController {
    private final UserSevice userSevice;

    @PostMapping(
            value = "/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseDTO<?> login(HttpServletRequest reqs, HttpServletResponse hRes, @RequestBody @Validated LoginReq.LoginDTO req) {
        return userSevice.login(req,reqs,hRes);
    }

    @PostMapping(
            value = "/mobileLogin"
    )
    public ResponseDTO<?> mobileLogin(HttpServletRequest reqs, HttpServletResponse hRes, @RequestBody LoginReq.MobileLoginDTO req) {
        return userSevice.mobileLogin(req,reqs,hRes);
    }

    @GetMapping(value = "/verity")
    public ResponseDTO<?> verity() {
        return userSevice.verity();
    }
    //logout
    @GetMapping(value = "/logout")
    public ResponseDTO<?> logout(HttpServletRequest hReq) {
        return userSevice.logout(hReq);
    }

    @GetMapping(value = "/buildMenu")
    public ResponseDTO<?> buildMenu() {
        return userSevice.buildMenu();
    }

    @GetMapping(value = "/getPgmInfo")
    public ResponseDTO<?> getPgmInfo(@RequestParam("pgmId") String pgmId) {
        return userSevice.getPgmInfo(pgmId);
    }

    @PostMapping(value = "/setUserInfo")
    public ResponseDTO<?> setUserInfo(HttpServletRequest req,@RequestBody SetUserDTO dto) {
        return userSevice.setUserInfo(req,dto);
    }
    @PostMapping(value = "/setUserInfoMgm")
    public ResponseDTO<?> setUserInfoMgm(@RequestBody InfraUser.SaveUserDTO dto) {
        return userSevice.setUserInfoMgm(dto);
    }
    //setUserDelete
    @GetMapping("/setUserDelete")
    public ResponseDTO<?> setUserDelete(@RequestParam("userId") String userId) {
        return userSevice.setUserDelete(userId);
    }

    @GetMapping("/getUserList2")
    public ResponseDTO<?> getUserList2(@RequestParam("depCode") String depCode,@RequestParam("userId") String userId,@RequestParam("userName") String userName,@RequestParam("usableFlag") String usableFlag) {
        return userSevice.getUserList(depCode,userId,userName,usableFlag);
    }


    @PostMapping("/setUserSign")
    public ResponseDTO<?> setUserSign(HttpServletRequest req, @RequestParam("files") List<MultipartFile> files) {
        return userSevice.setUserSign(req,files);
    }

    @GetMapping("/getUserSign")
    public ResponseDTO<?> getUserSign(@RequestParam("userId") String userId) {
        return userSevice.getUserSign(userId);
    }

    @GetMapping(value = "/getUserInfo2")
    public ResponseDTO<?> getUserInfo2(@RequestParam("userId") String userId)
    {
        return userSevice.getUserM010_003(userId);
    }

    @GetMapping(value = "/getUserRel")
    public ResponseDTO<?> getUserRel(@RequestParam("userSid") BigDecimal userSid, @RequestParam("usableFlag") String usableFlag) {

        return userSevice.getUserRel(userSid,usableFlag);
    }

    @PostMapping(value = "/setUserRel")
    public ResponseDTO<?> setUserRel(@RequestBody InfraUser.UserArrayRelDTO dtos) {

        return userSevice.setUserRel(dtos);
    }

    @PostMapping(value = "/delUserRel")
    public ResponseDTO<?> delUserRel(@RequestBody Map<String,List<InfraUser.UserRelDTO>> dtos) {

        if(dtos.get("DEL")==null){
            throw new SysException("setUserRel","요청데이터가 없습니다.");
        }

        return userSevice.delUserRel(dtos.get("DEL"));
    }

    @PostMapping(value = "/setUserGroup")
    public ResponseDTO<?> setUserGroup(@RequestBody InfraUser.UserGroupDTO dto) {

        return userSevice.setUserGroup(dto);
    }

    //getUserGroup

    @GetMapping(value = "/getUserGroup")
    public ResponseDTO<?> getUserGroup() {

        return userSevice.getUserGroup();
    }
    //setUserM010_014
    @PostMapping(value = "/setUserM010_014", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseDTO<?> setUserM010_014(@Validated @ModelAttribute InfraUser.UserRelFileDTO dto) {
        return userSevice.setUserM010_014(dto);
    }
    //getUserM010_004
    @GetMapping(value = "/getUserM010_004")
    public ResponseDTO<?> getUserM010_004(@RequestParam("userSid")BigDecimal userSid,
                                          @RequestParam("type")String type) {

        return userSevice.getUserM010_004(userSid,type);
    }
    //getUserP010_002
    @GetMapping(value = "/getUserP010_002")
    public ResponseDTO<?> getUserP010_002(@RequestParam("teamCode")String teamCode) {

        return userSevice.getUserP010_002(teamCode);
    }
}
