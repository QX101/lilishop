package cn.lili.modules.goods.entity.dos;

import cn.lili.mybatis.BaseIdEntity;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;

/**
 * 商品3D模型
 *
 * @author pikachu
 * @since 2023-01-01 00:00:00
 */
@Data
@TableName("li_goods_model")
@ApiModel(value = "商品3D模型")
public class GoodsModel extends BaseIdEntity {

    @CreatedBy
    @TableField(fill = FieldFill.INSERT)
    @ApiModelProperty(value = "创建者", hidden = true)
    private String createBy;

    /**
     * 商品主键
     */
    @ApiModelProperty(value = "商品id")
    private String goodsId;

    /**
     * 模型文件路径
     */
    @ApiModelProperty(value = "模型文件路径", required = true)
    private String modelUrl;

    /**
     * 模型预览图路径
     */
    @ApiModelProperty(value = "模型预览图路径")
    private String previewUrl;

    /**
     * 模型类型 (glb, gltf, obj, fbx等)
     */
    @ApiModelProperty(value = "模型类型")
    private String modelType;

    /**
     * 模型大小 (字节)
     */
    @ApiModelProperty(value = "模型大小")
    private Long modelSize;

    /**
     * 是否是默认模型 1是 0否
     */
    @ApiModelProperty(value = "是否是默认模型1   0没有默认")
    private Integer isDefault;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序", required = true)
    private Integer sort;

}