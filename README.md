# 商城订单履约与库存盘点对账系统

将支付、发货、取消通知还原为订单状态，再按 SKU 汇总已发货数量。仓库人员录入期初库存与实盘数后，可核对理论结存，识别盘盈或盘亏。

## 重放订单通知并核对库存

运行环境为 JDK 17。

```sh
java portfolio/FulfillmentReplay.java
```

本地双线程同时提交同一笔支付，再发货 2 件，最终只记 1 笔支付和 1 笔发货。期初 10 件、实盘 8 件时对平，实盘 9 件时定位到盘盈 1 件。

## 实现与文档

- [查看核心源码 · FulfillmentReplay.java](portfolio/FulfillmentReplay.java)
- [mall 业务实现](mall-portal/src/main/java/com/macro/mall/portal/service/impl/OmsPortalOrderServiceImpl.java)
- [接口、输入格式与示例](portfolio/README.md)

## 开源组件与许可

mall 提供订单、商品与库存服务。 [mall 固定版本](https://github.com/macrozheng/mall/tree/dcaa93b3150352e5044708d7211b5bed0af4509f) · [构建文档](README.upstream.md) · [许可说明](LICENSE)
