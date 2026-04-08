# Java 后端规则

## 并发敏感逻辑
- 涉及库存、余额、订单状态修改时，优先使用公司统一锁模板。
- 所有异常码统一从 ErrorCode 枚举中引用。

## Do
- 返回值统一使用 Result<T>
- 接口参数使用 Jakarta Validation
- 日志中带 requestId、skuId 等关键上下文
