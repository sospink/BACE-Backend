# API 接口简表（前端对接）

## 1. 认证
- POST `/api/auth/login`
  入参：`{username, password}`
  出参：`token + user`

- POST `/api/auth/logout`
  Header：`Authorization`

- GET `/api/auth/me`
  Header：`Authorization`

## 2. Registry
- POST `/api/chain/registry/register`
  入参：
  ```
  { "bizKeyText": "vote:v1", "contractAddress": "0x...", "active": true }
  ```

- POST `/api/chain/registry/get`
  入参：
  ```
  { "bizKeyText": "vote:v1" }
  ```

## 3. Entry 调用
- POST `/api/chain/invoke`
  入参：
  ```
  { "bizKey": "0x...", "method": "0x...", "dataHex": "0x..." }
  ```

- POST `/api/chain/query`
  入参：
  ```
  { "bizKey": "0x...", "method": "0x...", "dataHex": "0x..." }
  ```

## 4. 返回结构
```
{ "code": 0, "message": "成功", "data": ..., "traceId": "..." }
```
