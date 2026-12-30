<img src="screenshots/icon-512.png" width="96" alt="">

# Bitcoin

A Bitcoin wallet in black and white, for use with a hardware wallet or a wallet kept on the phone. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 7 or later.

| | | | |
|---|---|---|---|
| ![Transactions](screenshots/1-transactions.png) | ![Receive with an amount](screenshots/2-receive.png) | ![Confirm a send](screenshots/3-confirm.png) | ![Settings](screenshots/4-settings.png) |

*A testnet wallet from a public test phrase; testnet coins have no value.*

## Features

- **Hardware wallets:** sign over Bluetooth or USB.
- **Other wallets:** create or restore one on the phone, or watch one without its keys.
- **Control:** choose coins and fees.
- **Your own connection:** use Tor, a proxy or your own Electrum server.
- **Tap to pay:** two phones with this app pass a payment request; nothing is sent until you confirm.
- **Easy reading:** the phone's own font, no animations, with a dark mode.
- **Lock screen:** the bitcoin price through [Glance](https://github.com/wanderwildwood/hitome), if you switch it on.

Everything it does, in detail: [the guide](docs/GUIDE.md).

## Good to know

- On-chain Bitcoin only: no Liquid, Lightning, swaps, buying or two-factor accounts.
- Keep your recovery phrase yourself; it is the only backup of a wallet that counts.
- It installs beside Blockstream App. A wallet in one is not in the other until you add it again.

## Install

Download [zeni.apk](https://github.com/wanderwildwood/zeni/releases/latest/download/zeni.apk) and open it on the phone. For updates, use [InkWell](https://github.com/kongeskog/inkwell) or [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

No account, no ads and no tracking. To work, the wallet contacts outside servers, including an Electrum server that sees its addresses; you can use your own server or Tor. Your keys are never sent. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew :androidApp:assembleProductionFDroidRelease
```

The APK is for 64-bit ARM only. Without a signing key of your own in `signing/`, the APK comes out unsigned.

## Credits and license

An independent fork of Blockstream's [Green](https://github.com/Blockstream/green_android) (now Blockstream App), © Blockstream Corporation Inc. and contributors, GPL-3.0. **Not affiliated with, endorsed by or supported by Blockstream.** The wallet library is their GDK. [Lato](LICENSES/OFL-1.1.txt), inside Mudita's MMD library, is © Łukasz Dziedzic (SIL Open Font License 1.1).

[GPL-3.0-only](LICENSE). Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
