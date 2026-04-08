# 全局规则

## 编码要求
- Controller 只做参数接收与返回封装，不写业务逻辑。
- Service 承担核心业务逻辑。
- 禁止直接抛出 RuntimeException，统一使用 BizException。
- 所有关键业务动作必须打印审计日志。

## Git 提交建议
- feat: 新功能
- fix: 缺陷修复
- refactor: 重构
- test: 测试补充
