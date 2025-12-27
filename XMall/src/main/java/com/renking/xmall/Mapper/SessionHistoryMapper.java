package com.renking.xmall.Mapper;

import com.renking.xmall.Entity.SessionHistory;
import jakarta.websocket.Session;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Mapper
public interface SessionHistoryMapper {
    @Select("select * from session_history where session_id = #{sessionId} and user_id = #{userId}")
    List<SessionHistory> selectHistoriesBySessionIdAndUserId(@Param("sessionId") String sessionId,@Param("userId") Integer userId);

    @Insert("insert into session_history(session_id,user_id,content,role) values(#{sessionId},#{userId},#{message},#{role})")
    void addMessage(@Param("sessionId") String sessionId,@Param("role") String role,@Param("message") String message,@Param("userId") Integer userId);

    @Insert("insert into session_history(session_id,user_id,content,role) values(#{sessionId},#{userId},#{content},#{role})")
    Boolean insertSessionHistory(SessionHistory sessionHistory);
}
