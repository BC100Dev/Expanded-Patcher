# Expanded Patcher
Lucky Patcher had a good run. Expanded Patcher (EP) is what comes next.

Expanded Patcher is a free and open-source Android APK patching tool built for modern
Android, picking up where Lucky Patcher left off and actually keeping pace with where the
platform has gone. This time, root is optional, privilege escalations remains off the
roots (pun very much intended), patching is stable and the whole thing is community-driven,
allowing to put custom patches into the app itself.

## What does it do?
Expanded Patcher modifies Android apps directly on your device by operating on the
APK itself before it ever installs. The patched version is what lands on your system,
which means the result holds up across reboots, updates to EP itself, and general
day-to-day use. It also handles re-signing automatically, so split APK installs and app
updates do not fall apart after patching.

Alongside with that, EP allows app updating, where it takes the APK from the play store
and automatically re-applies the patches that you have applied already. EP runs an
always-available background service called EP Service, which you can toggle manually and
which starts up automatically when you open the app. That service is the backbone of how
EP communicates with the patching layer at whatever privilege level your device supports.

## Why Expanded Patcher?
Lucky Patcher was built for an older Android, and it is starting to show its cracks.
These are the areas, where EP actually moves the needle up a notch:

***Root is your choice, not a requirement***  
EP operates across three privilege levels, depending on what your device is capable of.
Base functionality works without root at all. Mid-level access comes through the very
same device itself that avoids tripping root detections. Full root is there for
operations that genuinely need it.

***Patching built for current Android***  
Lucky Patcher's patching engine has not meaningfully evolved alongside Android's APK
structure, DEX format changes, and the Play Integrity API. EP was built against the
current Android landscape from the start, which is where the real difference shows up on
anything newer than what LP was originally designed to handle.

***Automatic patch re-application on updates***  
When an app you have patched receives an update, EP downloads it in the background,
re-applies your patches, and queues it up ready for you to install. With the right device
privileges set up, EP can skip the manual installation step entirely and handle it for
you automatically, regardless of whether the update came from the Play Store or another
verifiable store.

***Designed around modern Android***  
EP was not retrofitted from an era before the Play Integrity API existed. It was built
with the current Android landscape in mind, which means fewer surprises as Google keeps
tightening the screws.

## AI Disclosure
Parts of this project were developed with the assistance of AI tools, including but not
limited to ChatGPT and Claude. This covers areas such as drafting documentation,
brainstorming features and accelerating certain parts of the development process.

All AI generated output has been reviewed, adjusted and intentionally integrated by the
developer. AI assistance does not replace authorship, it is a tool in the workflow like
any other. This disclosure exists in the interest of full transparency with the community.

ChatGPT has been used to generate the app icon. If it weren't for me that sucks in making
actual good assets that don't suck, I would genuinely leave ChatGPT alone on this one.
Claude is being used to speed up the development process and to fix bugs, specifically
Sonnet 4.6, despite it sucking balls.

I may or may not remake the app icon myself, since I have my own drawing tablet, but as
a quick app icon, I let ChatGPT make one quickly. Sorry for the anti-AI people that I'm
using these clankers btw.