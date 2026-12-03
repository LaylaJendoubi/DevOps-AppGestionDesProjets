# ---------- Étape 1 : build Angular ----------
FROM node:22-alpine AS build
WORKDIR /app
# URL de l'API vue depuis le navigateur (backend publié sur le port 8089 de la VM)
ARG API_URL=http://192.168.33.10:8089
COPY package*.json ./
RUN npm ci
COPY . .
RUN sed -i "s#http://localhost:8080#${API_URL}#g" src/app/services/*.ts \
 && npm run build

# ---------- Étape 2 : servir les fichiers avec Nginx ----------
FROM nginx:alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
EXPOSE 80
