# Portfolio extension

A host-only Java validator with a normalized bridge to order and SKU records. It demonstrates process-local replay idempotency, not database or distributed consistency. It includes a synthetic concurrent callback and inventory check.

Run from the repository root: `java portfolio/FulfillmentReplay.java`

Upstream: https://github.com/macrozheng/mall

Baseline: `dcaa93b3150352e5044708d7211b5bed0af4509f`
