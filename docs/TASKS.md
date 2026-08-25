# Workshop tasks

Pick any task — they are independent, so start with whatever interests you.
Bugs are written the way they arrived from the support queue: symptoms only.
When you fix a bug, also add a test that would have caught it.

Difficulty guide: 🟢 warm-up · 🟡 standard · 🔴 stretch

---

## Bugs

### BUG-1 🟡 — Freezer in Warehouse B shows 0.0 °C, constantly

Facility staff report that the freezer sensor in Warehouse B has shown
exactly **0.0 °C** on the dashboard for as long as anyone can remember. The
freezer is fine — a handheld thermometer shows roughly −20 °C inside. The
sensor vendor says the hardware is healthy and transmitting.

Oddly, the reading never changes at all, even though every other device
jitters around naturally.

*Acceptance: the Warehouse B freezer shows a plausible, moving temperature
around −20 °C, and a regression test covers the failure.*

### BUG-2 🟡 — Device page shows the wrong device

QA filed this one: open any device from the dashboard, then use the
**"All devices"** list on the left to switch to a different device. The URL
and the highlighted nav item change, but the page content — name, values,
history — still belongs to the *first* device you opened. Refreshing the
page (F5) shows the correct device again.

*Acceptance: switching devices via the sidebar always shows the selected
device's data, without a full page reload.*

### BUG-3 🔴 — "Last 24 hours" history is nearly empty

The device detail page claims to show the last 24 hours of readings, and the
backend seeds 48 hours of history for every active device. Yet the history
table only ever shows a couple of minutes' worth of readings. The readings
count stat agrees, so the data seems to be missing from the API response
itself, not just the table.

*Acceptance: `GET /api/devices/{id}/readings?hours=24` returns the full 24-hour
window, and a regression test covers the failure.*

---

## Feature requests

### FEATURE-1 🟡 — Alert thresholds

Facility staff want to define an allowed temperature range per device (for
example: the Lab 2 incubator must stay between 36 °C and 38 °C). When the
latest reading falls outside the range, the device should stand out.

Suggested scope:

- `minCelsius` / `maxCelsius` fields on a device (nullable = no threshold)
- A new `ALERT` status that wins over `ONLINE`/`STALE` when breached
- A visibly different badge on the dashboard and detail page
- Seed at least one device with thresholds so the feature is demoable

### FEATURE-2 🟢 — Search and filter on the dashboard

With dozens of devices the dashboard gets crowded. Add a search box that
filters devices by name or location as you type, and status filter buttons
(All / Online / Stale / Offline).

### FEATURE-3 🟡 — Export readings as CSV

Add `GET /api/devices/{id}/readings.csv?hours=24` returning the readings as
CSV (`timestamp,valueCelsius`), and a "Download CSV" button on the device
detail page.

### FEATURE-4 🔴 — Reading history chart

The history table is hard to read at a glance. Replace or complement it with
a line chart of the last 24 hours. You may add a charting library to the
frontend — pick one and justify the choice.

### FEATURE-5 🟢 — Show the reporting unit distinctly

The dashboard shows every value in °C regardless of what unit the device
itself reports in. Facility staff would like the device detail page to also
show the latest value converted **back** to the device's own reporting unit
(e.g. "77.4 K" for the LN2 tank), formatted sensibly.

---

## Suggested workflow

1. Ask Claude Code to explain the relevant part of the codebase first.
2. Use plan mode for anything non-trivial; review the plan before accepting.
3. Make Claude verify its own work: run the tests, run the app, check the UI.
4. Review the diff before you accept — you own the code you ship.
