package cn.lili.modules.goods.serviceimpl;

import cn.lili.modules.goods.entity.dos.GoodsModel;
import cn.lili.modules.goods.mapper.GoodsModelMapper;
import cn.lili.modules.goods.service.GoodsModelService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品3D模型业务层实现
 *
 * @author pikachu
 * @since 2023-01-01 00:00:00
 */
@Service
public class GoodsModelServiceImpl extends ServiceImpl<GoodsModelMapper, GoodsModel> implements GoodsModelService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(List<GoodsModel> goodsModelList, String goodsId) {
        //删除原来商品3D模型信息
        this.baseMapper.delete(new QueryWrapper<GoodsModel>().eq("goods_id", goodsId));
        //添加新的商品3D模型
        int i = 0;
        for (GoodsModel goodsModel : goodsModelList) {
            goodsModel.setGoodsId(goodsId);
            //默认第一个为默认模型
            goodsModel.setIsDefault(i == 0 ? 1 : 0);
            i++;
            this.baseMapper.insert(goodsModel);
        }
    }

    @Override
    public List<GoodsModel> goodsModelList(String goodsId) {
        return this.baseMapper.selectList(new QueryWrapper<GoodsModel>().eq("goods_id", goodsId));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeByGoodsId(String goodsId) {
        this.baseMapper.delete(new QueryWrapper<GoodsModel>().eq("goods_id", goodsId));
    }
}
