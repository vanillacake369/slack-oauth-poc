# Slack OAuth Proof of Concept

A Spring Boot application demonstrating Slack OAuth 2.0 integration with a clean architecture approach.

## Overview

This project implements a complete Slack OAuth 2.0 flow, allowing users to authorize your application to access their Slack workspace. It follows Domain-Driven Design (DDD) principles with a clean architecture pattern.

## Features

- **OAuth 2.0 Authorization Flow**: Complete implementation of Slack's OAuth 2.0 authorization
- **Token Exchange**: Secure exchange of authorization codes for access tokens
- **Error Handling**: Comprehensive error handling for various OAuth scenarios
- **Admin Interface**: Testing interface for simulating different OAuth scenarios
- **Clean Architecture**: DDD-based structure with clear separation of concerns

## Architecture

```
src/main/java/com/poc/slack/
├── domain/
│   └── slack/
│       ├── api/              # REST endpoints and DTOs
│       ├── infra/            # Infrastructure layer (Slack API client)
│       └── usecase/          # Business logic
└── global/                   # Cross-cutting concerns
    ├── annotation/           # Custom annotations
    ├── client/              # WebClient configuration
    ├── dto/                 # Shared DTOs
    ├── entity/              # Base entities
    ├── enums/               # Shared enums
    └── exception/           # Global exception handling
```

## Prerequisites

- Java 17 or higher
- Gradle 8.x
- A Slack App with OAuth configured

## Slack App Setup

1. **Create a Slack App**:
   - Go to [api.slack.com/apps](https://api.slack.com/apps)
   - Click "Create New App"
   - Choose "From scratch"
   - Enter your app name and select a workspace

2. **Configure OAuth & Permissions**:
   - Navigate to "OAuth & Permissions" in the sidebar
   - Add your redirect URL: `http://localhost:8080/oauth/slack/callback`
   - Add required scopes:
     - `incoming-webhook` - Send messages to channels
     - `commands` - Add slash commands
     - `chat:write` - Send messages as the app

3. **Get Your Credentials**:
   - Go to "Basic Information"
   - Copy your `Client ID` and `Client Secret`

## Installation

1. **Clone the repository**:
```bash
git clone https://github.com/yourusername/slack-oauth-poc.git
cd slack-oauth-poc
```

2. **Configure environment variables**:
```bash
export SLACK_CLIENT_ID=your_client_id_here
export SLACK_CLIENT_SECRET=your_client_secret_here
export SLACK_REDIRECT_URI=http://localhost:8080/oauth/slack/callback
```

Or create an `application-local.yml` file in `src/main/resources/`:
```yaml
slack:
  oauth:
    client-id: your_client_id_here
    client-secret: your_client_secret_here
    redirect-uri: http://localhost:8080/oauth/slack/callback
    scope: incoming-webhook,commands,chat:write
```

3. **Build the project**:
```bash
./gradlew build
```

4. **Run the application**:
```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080`

## Usage

### OAuth Flow

1. **Initiate Authorization**:
   - Navigate to `http://localhost:8080/oauth/slack/authorize`
   - You'll be redirected to Slack's authorization page
   - Click "Allow" to grant permissions

2. **Handle Callback**:
   - After authorization, Slack redirects to your callback URL
   - The application exchanges the code for an access token
   - Success or error page is displayed based on the result

### Admin Interface

Access the admin interface at `http://localhost:8080/oauth/slack/admin` to:
- Test different OAuth scenarios
- Simulate various error conditions
- Debug the OAuth flow

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/oauth/slack/authorize` | Initiates OAuth flow |
| GET | `/oauth/slack/callback` | Handles OAuth callback |
| GET | `/oauth/slack/admin` | Admin testing interface |

## Configuration

Key configuration properties in `application.yml`:

```yaml
slack:
  oauth:
    client-id: ${SLACK_CLIENT_ID}
    client-secret: ${SLACK_CLIENT_SECRET}
    redirect-uri: ${SLACK_REDIRECT_URI}
    scope: incoming-webhook,commands,chat:write
```

## Error Handling

The application handles various OAuth errors:

- `access_denied` - User denied authorization
- `invalid_client` - Invalid client credentials
- `invalid_code` - Invalid or expired authorization code
- `expired_code` - Authorization code has expired

## Testing

Run tests with:
```bash
./gradlew test
```

## Docker Support

Build Docker image using Jib:
```bash
./gradlew jibDockerBuild
```

## Dependencies

- **Spring Boot 3.5.4** - Application framework
- **Spring WebFlux** - Reactive web client
- **Slack SDK (Bolt) 1.18.0** - Slack API integration
- **Thymeleaf** - Template engine for UI
- **Lombok** - Boilerplate code reduction
- **SpringDoc OpenAPI** - API documentation

## Project Structure

```
slack-oauth-poc/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/poc/slack/
│   │   │       ├── domain/slack/     # Slack domain logic
│   │   │       └── global/           # Shared components
│   │   └── resources/
│   │       ├── templates/            # Thymeleaf templates
│   │       ├── application.yml       # Base configuration
│   │       └── slack/slack.yaml      # Slack configuration
│   └── test/                         # Test files
├── build.gradle                      # Build configuration
├── gradlew                           # Gradle wrapper
└── README.md                         # This file
```

## Security Considerations

- **Never commit credentials**: Always use environment variables or secure vaults
- **Use HTTPS in production**: Ensure redirect URI uses HTTPS
- **Validate state parameter**: Prevent CSRF attacks
- **Secure token storage**: Store tokens securely if persisting

## Troubleshooting

### Common Issues

1. **Invalid redirect URI**:
   - Ensure the redirect URI in Slack app settings matches exactly
   - Check for trailing slashes or protocol differences

2. **Invalid client credentials**:
   - Verify Client ID and Secret are correctly set
   - Check for extra spaces or newlines in environment variables

3. **Scope errors**:
   - Ensure requested scopes are added in Slack app settings
   - Some scopes require app review for public distribution

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Resources

- [Slack OAuth Documentation](https://api.slack.com/authentication/oauth-v2)
- [Slack API Documentation](https://api.slack.com/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Slack SDK for Java](https://slack.dev/java-slack-sdk/)

## Support

For issues and questions:
- Create an issue in the GitHub repository
- Check existing issues for similar problems
- Provide detailed reproduction steps for bugs