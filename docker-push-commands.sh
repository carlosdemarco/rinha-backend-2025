#!/bin/bash

# Step 1: Tag the existing image with the new name
echo "Tagging image ms-payments-native:latest as carlosdemarco/rinha-backend-2025:latest"
docker tag ms-payments-native:latest carlosdemarco/rinha-backend-2025:latest

# Step 2: Verify the image was tagged correctly
echo "Verifying the tagged image:"
docker images | grep carlosdemarco/rinha-backend-2025

# Step 3: Login to Docker Hub (uncomment if needed)
# echo "Logging in to Docker Hub:"
# docker login

# Step 4: Push the image to the registry
echo "Pushing image to Docker registry:"
docker push carlosdemarco/rinha-backend-2025:latest

echo "Done! Image has been pushed to the registry."