package com.hmdp.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.hmdp.dto.Result;
import com.hmdp.entity.Shop;
import com.hmdp.entity.ShopType;
import com.hmdp.mapper.ShopTypeMapper;
import com.hmdp.service.IShopTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import java.util.List;

import static com.hmdp.utils.RedisConstants.CACHE_SHOP_KEY;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
@Service
public class ShopTypeServiceImpl extends ServiceImpl<ShopTypeMapper, ShopType> implements IShopTypeService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * todo list的用法，怎么写
     * @return
     */
    @Override
    public Result queryTypeList() {
//        // 查询redis缓存
//        String shopTypeListJson = stringRedisTemplate.opsForValue().get(CACHE_SHOP_TYPE_KEY);
//        // 判断redis中是否有缓存
//        if(StrUtil.isNotBlank(shopTypeListJson)){
//            ShopType shopTypeList = JSONUtil.toBean(shopTypeListJson, List<ShopType>.class);
//            return Result.ok(shopTypeList);
//        }
//        // 不存在，查询数据库
//        Shop shop = getById(id);
//        // 数据库中不存在
//        if(shop == null){
//            return Result.fail("店铺不存在！");
//        }
//        // 写入redis
//        stringRedisTemplate.opsForValue().set(key,JSONUtil.toJsonStr(shop));
//        // 返回
        return Result.ok();
    }
}
