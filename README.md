# Multi-Domain JWT Security Spring Boot Application

This project demonstrates a production-style Spring Boot application that:

- Supports multiple DNS domains
- Applies domain-based access control
- Uses JWT authentication
- Restricts endpoints for external domains
- Allows full access for internal domains

It simulates real enterprise SaaS security architecture.

---

## 🚀 Features

✅ JWT authentication  
✅ Domain-based firewall rules  
✅ External domain restrictions  
✅ Internal domain full access  
✅ Config-driven security  
✅ Stateless authentication  
✅ Production-ready filter architecture  
✅ Local DNS simulation support  

---
## 🧠 Architecture
Client
↓
Spring Security (JWT Filter)
↓
DomainAccessFilter
↓
Controller


Layered security:

- JWT verifies user
- Domain filter verifies DNS access
- Controller serves request

---

## 🌍 Domain Rules

Configured in `application.yml`:

```yaml
app:
  domain-access:
    allowed-domains:
      - externalhrms.com
      - externalpolicy.com
    allowed-paths:
      - /login
      - /logout
-------
Behavior:

Domain	Endpoint	Access
external	/login	✅ allowed
external	/dashboard	❌ blocked
internal	any	✅ allowed


Edit your hosts file:

Windows
C:\Windows\System32\drivers\etc\hosts

Add:
127.0.0.1 externalhrms.com
127.0.0.1 externalpolicy.com
127.0.0.1 internalhrms.com
127.0.0.1 internalpolicy.com


