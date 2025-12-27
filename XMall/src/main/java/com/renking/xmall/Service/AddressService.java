package com.renking.xmall.Service;

import com.renking.xmall.Entity.Dto.AddressDto;

import java.util.List;

public interface AddressService {
    Boolean addAddress(AddressDto addressDto);

    Boolean editAddress(AddressDto addressDto);

    Boolean deleteAddress(AddressDto addressDto);

    List<AddressDto> getAddressList(Integer userId);

    AddressDto getAddress(Integer id, Integer userId);
}
