# Local Postman evidence — Days 01–04

Actual Postman Web screenshots supplied by Mohammed Saalif Udyawar, captured on his Mac on 29 December 2026 (IST) using a connected local Postman Desktop Agent. Only the Chrome tab strip (top 41 pixels) was removed from each original image. The URL bar and actual Postman content are preserved pixel-for-pixel. The original and cropped SHA-256 values are recorded below. All requests targeted the real locally running exercises.

| Day | Requests | Assertions passed | Failures | Errors | Verification |
|---|---:|---:|---:|---:|---|
| 01 | 7 | 15 | 0 | 0 | In-memory Spring REST CRUD; expected HTTP 404 |
| 02 | 10 | 18 | 0 | 0 | Actual MySQL 8.0.41 JDBC, seeded data, filtering, CRUD |
| 03 | 12 | 21 | 0 | 0 | Actual MySQL JPA relations, pagination, sorting, JPQL, CRUD |
| 04 | 12 | 22 | 0 | 0 | Actual MySQL CRUD; correct validation 400, duplicate 409, missing ID 404 |

The separate Day 04 requests resent after the collection ran had empty temporary variables. Those screenshots are not included as passing evidence; the runner shows the original ordered execution. This package does not establish any other day or capstone result.

## Screenshot inventory

| Path | Original capture filename | Original SHA-256 | Cropped PNG SHA-256 |
|---|---|---|---|
| `Lab-Practice-Exercises/Day-01-Spring-REST/screenshots/postman-local-bottom.png` | Screenshot 2026-12-29 at 3.48.10 PM.png | d683b3c6b78f865a82e20db3bbd9ae4b370bf239cd64e416357e76179185061c | 8881b600d95fdb787079d4df262c586d4d3ff55aad2aa4fc2b1233fcbc86bd35 |
| `Lab-Practice-Exercises/Day-01-Spring-REST/screenshots/postman-local-get.png` | Screenshot 2026-12-29 at 3.48.41 PM.png | f654d559b23edfd28b29d984792a122107790a9d2af34614410d7e62b5f565ef | d5f6fc020a14955efa9eccc50670a95706f286afd0d503627787c82700deabb4 |
| `Lab-Practice-Exercises/Day-01-Spring-REST/screenshots/postman-local-top.png` | Screenshot 2026-12-29 at 3.47.58 PM.png | da04c88c878f38d6e5d92bd9a3f6450d541c71e9c912c6986a0222668c23427d | 6504f10b426a33099a7e6c66a3eba5f59fb82f1c13f8277b789ae83d8f6ffec2 |
| `Lab-Practice-Exercises/Day-02-Spring-Data-JPA/screenshots/postman-local-bottom.png` | Screenshot 2026-12-29 at 3.36.17 PM.png | 3dde1586c27fc749764d5a009ae7bce7b8e453ee5cfccc06205664596a3e2fbd | f7d7971094151606c1fae5641b49546c991c52d2ed73f6c2a0d8a9ee442003ba |
| `Lab-Practice-Exercises/Day-02-Spring-Data-JPA/screenshots/postman-local-get.png` | Screenshot 2026-12-29 at 3.39.47 PM.png | 2babccb35ed8b2850e6d0d1e1bcaa6a7a36c0c4ad7abb57362c7cfa7ce6c5d7c | a7c06e770222f2922f323366f838e53987b81344a147e28b20953fb82c536f3c |
| `Lab-Practice-Exercises/Day-02-Spring-Data-JPA/screenshots/postman-local-middle.png` | Screenshot 2026-12-29 at 3.36.14 PM.png | e4baffe9d898ba441d20c1b699cfd52de135e7de2013b6c26e0270b94b3fc9a2 | b053bf1a61d684f47127b43b5345163cf1039bfdc392822c785b33a059701f4f |
| `Lab-Practice-Exercises/Day-02-Spring-Data-JPA/screenshots/postman-local-top.png` | Screenshot 2026-12-29 at 3.36.06 PM.png | 2a6f2ea9a4e45044f845115274d54ac56a8597317c3d5f5e0043441b0d2d8211 | 9a60d6eb08943a9324a3f020c7986d493a963e2abbca8decd7f54d904039e7cf |
| `Lab-Practice-Exercises/Day-03-JPA-Advanced/screenshots/postman-local-bottom.png` | Screenshot 2026-12-29 at 3.56.34 PM.png | 019d66ba8ec43d90a7ec79cdf285dc252af9ac58625c3871296af9971b043571 | 56e3f1909b856ed0f725c4455bb5a1f82a4c795b24dd23cd3eaa3b1e83e7aeab |
| `Lab-Practice-Exercises/Day-03-JPA-Advanced/screenshots/postman-local-middle.png` | Screenshot 2026-12-29 at 3.56.29 PM.png | f5c7f37b8791bc101ae708b02ed2c4dca6cfe012297a8f21162d57e836e9ab68 | 2cd3862d41929de956c3526b7443d2eec3096549738b29c5b5dc0d3a0605b716 |
| `Lab-Practice-Exercises/Day-03-JPA-Advanced/screenshots/postman-local-top.png` | Screenshot 2026-12-29 at 3.56.24 PM.png | 1b2c8e16fb6df5182cc169bac21c0f119b1ff06c153c7950576462f4b63faf06 | 7cab17569308ecb6be2b1e24793d824cdb36e261d2dd1f47bfc99dc1c8941fc7 |
| `Lab-Practice-Exercises/Day-04-Exception-Handling/screenshots/postman-local-bottom.png` | Screenshot 2026-12-29 at 4.04.01 PM.png | 248d5f6c650ab7e610d9f8a20543919a9244485a779f748a7708d785ab7ca62b | c48521fd5bf729fbedb49483405b134542c8f24bcd09fd4dd351c9e0cb63aca4 |
| `Lab-Practice-Exercises/Day-04-Exception-Handling/screenshots/postman-local-invalid.png` | Screenshot 2026-12-29 at 4.06.08 PM.png | da23af90a2418770b339af177f32c5ea7c7743962f1cfcc9cdc2b97e065a7838 | a3a2289389725c3371cff9ddda55d6ae4789c590859c8c62d3fd0868d77a5486 |
| `Lab-Practice-Exercises/Day-04-Exception-Handling/screenshots/postman-local-middle.png` | Screenshot 2026-12-29 at 4.03.56 PM.png | 0af35a7f199875de25d471b8079169ccd64c0385dc106bfb902e2afd545f2c62 | 5fe66cbc3d016e73daaaef9fe8cc141e035603b037327731f708160d6ba80349 |
| `Lab-Practice-Exercises/Day-04-Exception-Handling/screenshots/postman-local-top.png` | Screenshot 2026-12-29 at 4.03.35 PM.png | 3f9c45aaaaea4ac88a31b8000f7e82ac90cf6fd0d597bd9915839282234c2083 | 42205069c2c3cd549fac95ff486fb4bd1b8ccc728cbe69a7d1499950e63f33b9 |
