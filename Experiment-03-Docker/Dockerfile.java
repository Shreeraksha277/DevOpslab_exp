
FROM httpd:latest
COPY index.html /usr/local/apache2/htdocs/

  docker build -t dclock:1.0 .
  docker run -d --name clock -p 8002:80 dclock:1.0

   docker login
  
  docker tag sha256:615df5495001663b6853b31446bcef345c469343fd7ed7a58a1666c9da6b1b4d shreeraksha277/dclock:1.0
  docker tag image_id username/inamge_name

  docker push shreeraksha277/dclock:1.0
  docker push username/image_name

  docker pull shreeraksha277/dclock:1.0
  docker run -d --name clock-hub -p 8003:80 shreeraksha277/dclock:1.0
