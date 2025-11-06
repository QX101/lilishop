package cn.lili.modules.goods.service;

import cn.lili.modules.goods.entity.dos.GoodsModel;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 商品3D模型业务层
 *
 * @author pikachu
 * @since 2023-01-01 00:00:00
 */
public interface GoodsModelService extends IService<GoodsModel> {
    /**
     * 添加商品3D模型
     *
     * @param goodsModelList 商品3D模型列表
     * @param goodsId        商品ID
     */
    void add(List<GoodsModel> goodsModelList, String goodsId);

    /**
     * 根据商品 id查询商品3D模型
     *
     * @param goodsId 商品ID
     * @return 商品3D模型列表
     */
    List<GoodsModel> goodsModelList(String goodsId);

    /**
     * 根据商品 id删除商品3D模型
     *
     * @param goodsId 商品ID
     */
    void removeByGoodsId(String goodsId);
}