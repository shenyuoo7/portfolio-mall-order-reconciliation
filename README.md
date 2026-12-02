# 商城订单履约与库存盘点对账系统

将支付、发货、取消通知还原为订单状态，再按 SKU 汇总已发货数量。仓库人员录入期初库存与实盘数后，可核对理论结存，识别盘盈或盘亏。

**[查看核心源码 · `FulfillmentReplay.java`](portfolio/FulfillmentReplay.java)**

## 快速运行

在本仓库根目录运行。环境要求：JDK 17。

```sh
java portfolio/FulfillmentReplay.java
```

## 验证范围

本地双线程同时提交同一笔支付，再发货 2 件，最终只记 1 笔支付和 1 笔发货。期初 10 件、实盘 8 件时对平，实盘 9 件时定位到盘盈 1 件。

[输入格式、接口说明与更多用法](portfolio/README.md)

## 接口与来源

本仓库包含 mall 工程快照，本页介绍的实现位于 `portfolio/`。[原工程说明](README.upstream.md) · [来源与对应版本](portfolio/UPSTREAM.md)
