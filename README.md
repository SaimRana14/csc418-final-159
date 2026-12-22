# CSC418 ShopCalc 159

Registration: FA23-BSE-159

Personal values:
- Application port: 8159
- Formula: score(x) = 8x + 3
- score(5) = 43 and score(7) = 59
- HighCPU threshold: 75%
- Prometheus scrape interval: 10s
- Image and container: shopcalc-159

The application is built with Maven, tested with JUnit, packaged in Docker, checked by GitHub Actions for amd64 and arm64, deployed by Jenkins after approval, and monitored by Prometheus and node_exporter installed through Ansible.
