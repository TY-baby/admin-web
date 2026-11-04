package com.feitu.app.app.mapper;

import com.feitu.app.app.domain.FeituFriend;
import com.github.yulichang.base.MPJBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 淼宇
 * @description 针对表【feitu_friend(用户关注表)】的数据库操作Mapper
 * @createDate 2023-10-25 14:05:54
 * @Entity generator.domain.FeituFriend
 */
@Mapper
public interface FeituFriendMapper extends MPJBaseMapper<FeituFriend> {

    /***
     *	\* @param userId 用户id
     *	\* @param friendId 操作人id
     *	\* @return boolean
     *  \* @Date 2023/12/7 10:56
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id插入数据
     **/
    boolean insertBy(@Param("userId")Long userId, @Param("friendId")Long friendId);

    /***
     *	\* @param userId 自己id
     *	\* @param friendId 操作人id
     *	\* @return com.feitu.app.app.domain.FeituFriend
     *  \* @Date 2023/12/7 10:33
     *  \* @Author Predator
     *  \* @Description
     *  \* 查询逻辑删除包含内的关注数据
     **/
    FeituFriend existUserId(@Param("userId") Long userId, @Param("friendId") Long friendId);

    /***
     *	\* @param id 用户id
     *	\* @param status 状态
     *	\* @return boolean
     *  \* @Date 2023/12/7 10:34
     *  \* @Author Predator
     *  \* @Description
     *  \*  关注操作修改del_flag
     **/
    boolean updateStatus(@Param("id") Integer id, @Param("status") Integer status);

    /***
     *	\* @param userId 用户id
     *	\* @return java.util.List<Long> 好友id
     *  \* @Date 2023/11/25 17:47
     *  \* @Author Predator
     *  \* @Description
     *  \*  id用户获取好友
     **/
    List<Long> MutualAttention(Long userId);

    /***
     *	\* @param friendId 好友id
     *	\* @return boolean
     *  \* @Date 2023/11/28 15:40
     *  \* @Author Predator
     *  \* @Description
     *  \*  删除好友
     **/
    boolean DelMutualAttention(@Param("userId") Long userId, @Param("friendId") Long friendId);


}




