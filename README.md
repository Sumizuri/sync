# Sumizuri sync

The sync server of [Sumizuri](https://github.com/not-akari/sumizuri), and the code it shares with the app.

## What is here

| Folder | What it holds |
| --- | --- |
| `core` | The part the app and the server share: the protocol, locked rows and the crypto. It builds for Android, the desktop and the iPhone. |
| `server` | The server. Libraries stay locked on it, so it can not read them. |

## Run a server

Use the Docker image. The guide [Run your own sync server](https://sumizuri.notakari.com/sync-server) has the steps.

The files to start it are in `server/deploy`, and each release has them too.

```sh
docker pull ghcr.io/sumizuri/sumizuri-sync:latest
```

## Build

You need Java 21 and the Android SDK, since the shared code also builds for Android.

```sh
./gradlew :server:installDist
```

The server lands in `server/build/install/server`. To run it from Gradle, put a `.env` in `server` and run `./gradlew :server:run`. The example in `server/deploy/sumizuri.env.example` lists every setting.

## In the app

The app keeps this repo as a git submodule in its `sync` folder, and builds `core` from there. Clone the app with `--recurse-submodules`, or run `git submodule update --init` in a clone you have.

A change to `core` is made here first. The app then moves its submodule to the new commit.

## Release

Push a tag such as `v0.2.0`. The release workflow builds the image for x86 and ARM, puts it on the registry with the version and `latest`, and makes a release with the files to run it.

## License

GPL 3.0, the same as the app. See [LICENSE](LICENSE).
