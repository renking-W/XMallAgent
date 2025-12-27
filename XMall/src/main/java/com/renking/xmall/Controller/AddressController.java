package com.renking.xmall.Controller;

import com.renking.xmall.Config.StatusCode;
import com.renking.xmall.Entity.Dto.AddressDto;
import com.renking.xmall.Entity.Result;
import com.renking.xmall.Service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    /**
     * 添加地址
     * @param addressDto
     * @return
     */
    @PostMapping("/add")
    public Result<Boolean> addAddress(@RequestBody AddressDto addressDto){
        Boolean flag = addressService.addAddress(addressDto);
        if(Boolean.TRUE.equals(flag)) return Result.success(flag);
        else return Result.failure(StatusCode.ADDRESS_ADD_ERROR, "添加地址失败！");
    }

    /**
     * 修改地址
     * @param addressDto
     * @return
     */
    @PutMapping("/edit")
    public Result<Boolean> editAddress(@RequestBody AddressDto addressDto){
        Boolean flag = addressService.editAddress(addressDto);
        if(Boolean.TRUE.equals(flag)) return Result.success(flag);
        else return Result.failure(StatusCode.ADDRESS_EDIT_ERROR, "修改地址失败！");
    }

    /**
     * 删除地址
     * @param addressDto
     * @return
     */
    @DeleteMapping("/delete")
    public Result<Boolean> deleteAddress(@RequestBody AddressDto addressDto){
        Boolean flag = addressService.deleteAddress(addressDto);
        if(Boolean.TRUE.equals(flag)) return Result.success(flag);
        else return Result.failure(StatusCode.ADDRESS_DELETE_ERROR, "删除地址失败！");
    }
    /**
     * 获取地址列表
     * @param userId
     * @return
     */
    @GetMapping("/list/{userId}")
    public Result<List<AddressDto>> getAddressList(@PathVariable(value = "userId") Integer userId){
        List<AddressDto> addressList = addressService.getAddressList(userId);
        return Result.success(addressList);
    }

    /**
     * 获取地址详情
     * @param id
     * @return
     */
    @GetMapping("/get/{id}")
    public Result<AddressDto> getAddress(@PathVariable(value = "id") Integer id,
                                         @RequestParam(value = "userId") Integer userId){
        AddressDto addressDto = addressService.getAddress(id,userId);
        return Result.success(addressDto);
    }

}
