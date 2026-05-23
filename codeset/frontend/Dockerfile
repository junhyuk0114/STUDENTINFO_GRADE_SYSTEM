# =========================================================
# 프론트엔드 컨테이너 - nginx 웹 서버를 사용합니다.
#
# nginx는 정적 파일(HTML)을 빠르게 제공하고,
# API 요청은 백엔드 컨테이너로 중계(프록시)하는 역할을 합니다.
# =========================================================
FROM nginx:latest

# nginx 설정 파일을 컨테이너 안으로 복사합니다.
# nginx.conf에는 정적 파일 서빙과 /student/, /score/ 프록시 설정이 담겨 있습니다.
COPY nginx.conf /etc/nginx/conf.d/default.conf

# index.html을 nginx가 정적 파일을 서빙하는 기본 경로에 복사합니다.
COPY index.html /usr/share/nginx/html/index.html

# 80번 포트를 외부에 노출합니다. (docker-compose.yml에서 호스트 80:컨테이너 80으로 연결)
EXPOSE 80
