package com.renking.xmall.Mapper;

import com.renking.xmall.Entity.Address;
import com.renking.xmall.Entity.Dto.AddressDto;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AddressMapper {

    Boolean insertAddress(Address addressDto);

    Boolean updateAddressById(Address address);

    @Delete("delete from address where id = #{id}")
    Boolean deleteAddressById(Integer id);

    List<AddressDto> selectAddressListByUserId(Integer userId);

    AddressDto selectAddressById(Integer id);
}
