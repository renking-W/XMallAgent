package com.renking.xmall.Service.Impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.renking.xmall.Common.exception.ServiceException;
import com.renking.xmall.Config.RedisConfig;
import com.renking.xmall.Config.StatusCode;
import com.renking.xmall.Entity.Address;
import com.renking.xmall.Entity.Dto.AddressDto;
import com.renking.xmall.Mapper.AddressMapper;
import com.renking.xmall.Service.AddressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;


@Service
@RequiredArgsConstructor
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressMapper addressMapper;
    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public Boolean addAddress(AddressDto addressDto) {
        //获取缓存key
        String key = RedisConfig.ADDRESS_INFO_KEY + ":" + addressDto.getUserId();
        Address address = new Address();
        BeanUtils.copyProperties(addressDto,address);
        try {
            Boolean flag = addressMapper.insertAddress(address);
            //删除缓存
            stringRedisTemplate.delete(key);
            return flag;
        } catch (Exception e) {
            log.error("添加地址失败！",e);
            throw new ServiceException("添加地址失败！", StatusCode.ADDRESS_ADD_ERROR);
        }
    }

    @Override
    public Boolean editAddress(AddressDto addressDto) {
        //获取缓存key
        String key = RedisConfig.ADDRESS_INFO_KEY + ":" + addressDto.getUserId();
        Address address = new Address();
        BeanUtils.copyProperties(addressDto,address);
        try {
            Boolean flag = addressMapper.updateAddressById(address);
            //删除缓存
            stringRedisTemplate.delete(key);
            return flag;
        } catch (Exception e) {
            log.error("修改地址失败！",e);
            throw new ServiceException("修改地址失败！", StatusCode.ADDRESS_EDIT_ERROR);
        }
    }

    @Override
    public Boolean deleteAddress(AddressDto addressDto) {
        String key = RedisConfig.ADDRESS_INFO_KEY + ":" + addressDto.getUserId();
        try {
            Boolean flag = addressMapper.deleteAddressById(addressDto.getId());
            //删除缓存
            stringRedisTemplate.delete(key);
            return flag;
        } catch (Exception e) {
            log.error("删除地址失败！",e);
            throw new ServiceException("删除地址失败！", StatusCode.ADDRESS_DELETE_ERROR);
        }
    }

    @Override
    public List<AddressDto> getAddressList(Integer userId) {
        //获取缓存
        String key = RedisConfig.ADDRESS_INFO_KEY + ":" + userId;
        String jsonStr = stringRedisTemplate.opsForValue().get(key);
        List<AddressDto> addressList = null;
        //缓存存在
        if(jsonStr != null && !jsonStr.equals("null")){
            try {
                addressList = objectMapper.readValue(jsonStr, new TypeReference<List<AddressDto>>() {});
            } catch (JsonProcessingException e) {
                log.error("数据解析失败！", e);
                throw new ServiceException("数据解析失败！", StatusCode.DATA_PARSE_ERROR);
            }
            return addressList;
        }
        //数据库查询
        addressList = addressMapper.selectAddressListByUserId(userId);
        try {
            jsonStr = objectMapper.writeValueAsString(addressList);
        } catch (JsonProcessingException e) {
            log.error("数据解析失败！", e);
            throw new ServiceException("数据解析失败！", StatusCode.DATA_PARSE_ERROR);
        }
        //缓存
        stringRedisTemplate.opsForValue().set(key,jsonStr,RedisConfig.ADDRESS_INFO_EXPIRE_TIME, TimeUnit.SECONDS);
        return addressList;
    }

    @Override
    public AddressDto getAddress(Integer id, Integer userId) {
        AddressDto tarDto = new AddressDto();
        //获取缓存
        String key = RedisConfig.ADDRESS_INFO_KEY + ":" + userId;
        String jsonStr = stringRedisTemplate.opsForValue().get(key);
        List<AddressDto> addressList = null;
        //缓存存在
        if(jsonStr != null && !jsonStr.equals("null")){
            try {
                addressList = objectMapper.readValue(jsonStr, new TypeReference<List<AddressDto>>() {});
            } catch (JsonProcessingException e) {
                log.error("数据解析失败！", e);
                throw new ServiceException("数据解析失败！", StatusCode.DATA_PARSE_ERROR);
            }
            for(int i = 0; i < addressList.size(); i++){
                if(addressList.get(i).getId().equals(id)){
                    tarDto = addressList.get(i);
                    break;
                }
            }
            return tarDto;
        }
        tarDto = addressMapper.selectAddressById(id);
        return tarDto;
    }
}
