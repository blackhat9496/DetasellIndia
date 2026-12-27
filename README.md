# DataSell India — Android starter

A Kotlin + Jetpack Compose Android prototype for an internet-services marketplace.

## Included
- Home dashboard
- Buy offers screen with clearly marked sample listings
- Sell offer form that saves only a local UI draft
- Wallet placeholder
- Recharge marketplace and hotspot-access service types
- Jio, Airtel, Vi, BSNL and Other network selector

## Important limitations
This is a UI starter, not a production marketplace. It does not transfer mobile data, create real offers, authenticate users, collect money, or provide internet access.

An ordinary Android app cannot move a carrier's prepaid/postpaid data quota between arbitrary SIM numbers. Before enabling sales:
1. Obtain written approval and technical integration details from each operator for any data-pack resale or transfer.
2. For hotspot access, confirm that the operator plan and terms permit paid sharing; design consent, session limits and abuse controls.
3. Use a compliant payment provider and server-side payment verification. Never trust client-side payment success.
4. Add OTP authentication, backend APIs, database security rules, audit logs, refunds and customer support.
5. Have Indian legal, tax, privacy and telecom compliance reviewed before launch.

## Open in Android Studio
1. Install Android Studio with Android SDK 35.
2. Open this folder (`DataSellIndia`) in Android Studio.
3. Allow Gradle sync.
4. Run on an Android 8.0+ device or emulator.

Package: `in.datasellindia.app`

## Suggested next implementation milestones
- Firebase Phone Auth with abuse protection
- Firestore-backed offers and user profiles
- Cloud Functions / trusted backend for order state
- Payment gateway integration after business approval
- Operator-authorized recharge or data service API
- Admin moderation and support console

## Demo data
The offers shown in the Buy screen are static sample UI content and must not be represented as available products.
