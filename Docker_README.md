# Selenium Grid Docker Setup

This repository contains a Docker Compose configuration for running Selenium Grid with Chrome and Firefox browser nodes on ARM64 architecture (Apple Silicon Macs).

## Overview

The setup creates a complete Selenium Grid environment with:
- Selenium Hub - coordinates test distribution
- Chrome Node - runs tests in Chromium browser
- Firefox Node - runs tests in Firefox browser

## Requirements~~~~

- Docker Desktop for Mac
- Apple Silicon Mac (M1/M2/M3)

## Docker Installation

1. Download Docker Desktop for Mac from the [official Docker website](https://www.docker.com/products/docker-desktop/)
2. Install Docker Desktop by dragging it to your Applications folder
3. Launch Docker Desktop and complete the initial setup
4. Docker Compose is included with Docker Desktop - no separate installation needed

Note: Depending on your Docker Desktop version, you may use either `docker-compose` (with a hyphen) or `docker compose` (with a space). This README uses the hyphenated version.

## Quick Start

1. Clone this repository
2. Run `docker-compose up -d`
3. Access the Selenium Grid console at http://localhost:4444/ui
4. Connect your tests to http://localhost:4444/wd/hub

## Docker Compose File

```yaml
services:
  selenium-hub:
    image: seleniarm/hub:latest
    platform: linux/arm64
    container_name: selenium-hub
    ports:
      - "4442:4442"
      - "4443:4443"
      - "4444:4444"

  chrome:
    image: seleniarm/node-chromium:latest
    platform: linux/arm64
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
      - SE_NODE_MAX_SESSIONS=5
    shm_size: '2gb'

  firefox:
    image: seleniarm/node-firefox:latest
    platform: linux/arm64
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
      - SE_NODE_MAX_SESSIONS=5
    shm_size: '2gb'
```

## How Docker Is Used

Docker provides several key benefits in this setup:

1. **Containerization**: Packages Selenium Hub and browsers with all dependencies
2. **ARM Compatibility**: Uses `seleniarm` images built specifically for ARM64 architecture
3. **Isolation**: Each browser runs in its own container
4. **Networking**: Automatic virtual network setup between hub and nodes
5. **Resource Control**: Prevents browser crashes with appropriate memory allocation
6. **Easy Cleanup**: Stop all components with `docker-compose down`

## Troubleshooting

- If containers fail to start, check Docker logs: `docker logs selenium-hub`
- Verify Grid status at http://localhost:4444/ui
- Ensure you're using ARM-compatible images (`seleniarm/*`)

## Stopping the Grid

Run `docker-compose down` to stop and remove all containers.

## Docker Commands Reference

- Start the grid: `docker-compose up -d`
- View running containers: `docker ps`
- View container logs: `docker logs selenium-hub`
- Stop the grid: `docker-compose down`
- Check Docker installation: `docker --version` and `docker-compose version`