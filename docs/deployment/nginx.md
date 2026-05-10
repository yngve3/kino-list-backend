# Nginx

Nginx runs as a Docker Compose service and proxies HTTP traffic to the `api` service.

Config file:

```text
deploy/nginx/conf.d/default.conf
```

The config uses Docker DNS resolver `127.0.0.11` so requests can resolve the scaled `api` service inside the Compose network.

Local URL:

```text
http://localhost:8080
```

In `dev` and `prod`, `kinolist_nginx_http_port` is set in Ansible inventory variables.

TLS is intentionally not configured yet. Add HTTPS after a real domain and certificate strategy are chosen.

