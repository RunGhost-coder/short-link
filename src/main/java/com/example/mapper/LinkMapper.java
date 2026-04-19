package com.example.mapper;

import com.example.entity.Link;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LinkMapper {
    @Insert("INSERT INTO link(short_code,long_url,click_count) VALUES(#{shortCode}, #{longUrl}, #{clickCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Link link);

    @Select("SELECT * FROM link WHERE short_code = #{shortCode}")
    Link  findByShortCode(String shortCode);

    @Update("UPDATE link SET click_count=#{clickCount} WHERE short_code=#{shortCode} ")
    int updateClickCount(@Param("shortCode") String shortCode, @Param("clickCount") Integer clickCount);

}
