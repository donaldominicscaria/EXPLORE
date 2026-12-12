---
name: "EXPLORE"
description: "Dark-mode Android Material 3 design system for EXPLORE, an AI-powered face-grouping photo gallery."
---

## Overview

EXPLORE is an intelligent, minimal, and serene Android photo gallery built around automatic face recognition ("Every face has a place."). The design language pairs deep obsidian-charcoal surfaces with Electric Violet (`#8B5CF6`) and Soft Lavender (`#A78BFA`) accents so photography remains the hero while AI-driven organization feels effortless and refined.

The interface follows Android Material 3 principles with edge-to-edge layouts, generous 20px horizontal breathing room, tonal surface elevation without heavy drop shadows, and crisp Inter typography.

## Colors

The palette is dark-first, anchored by `#101014` background and layered charcoal surfaces (`#19191F`, `#1E1E27`, `#22222B`). Electric Violet (`#8B5CF6`) and Primary Dark (`#6D28D9`) are reserved for primary actions, active states, and brand highlights; violet gradients are used sparingly on high-priority buttons and the brand mark.

- **Primary & Primary Dark:** Electric Violet (`#8B5CF6`) and Deep Violet (`#6D28D9`) for primary CTAs, active navigation indicators, and brand accents.
- **Secondary:** Soft Lavender (`#A78BFA`) for subtle highlights, AI face-detection rings, and secondary interactive states.
- **Surfaces:** Four-step dark neutral hierarchy (`background` → `surface` → `card-background` → `elevated-surface`) separated by subtle `#30303A` dividers.
- **Text:** High-contrast lavender-tinted white (`#F5F3FF`) for primary copy, cool zinc (`#A1A1AA`) for secondary copy, and muted zinc (`#71717A`) for metadata.

```yaml
colors:
  primary: "#8B5CF6"
  on-primary: "#0F0F13"
  primary-dark: "#6D28D9"
  on-primary-dark: "#F5F3FF"
  secondary: "#A78BFA"
  on-secondary: "#101014"
  background: "#101014"
  on-background: "#F5F3FF"
  surface: "#19191F"
  on-surface: "#F5F3FF"
  elevated-surface: "#22222B"
  on-elevated-surface: "#F5F3FF"
  card-background: "#1E1E27"
  on-card-background: "#F5F3FF"
  text-primary: "#F5F3FF"
  text-secondary: "#A1A1AA"
  text-muted: "#71717A"
  success: "#22C55E"
  on-success: "#101014"
  warning: "#F59E0B"
  on-warning: "#101014"
  error: "#EF4444"
  on-error: "#101014"
  divider: "#30303A"
```

## Typography

**Inter** is used across all display, heading, body, and metadata roles for crisp legibility on high-DPI Android displays. Numeric counts (photo totals, face cluster counts, timestamps) always use `tabular-nums`.

```yaml
typography:
  headline-lg:
    fontFamily: "Inter"
    fontSize: 26px
    fontWeight: 700
    lineHeight: 32px
    letterSpacing: -0.4px
  headline-md:
    fontFamily: "Inter"
    fontSize: 20px
    fontWeight: 600
    lineHeight: 26px
    letterSpacing: -0.2px
  title-md:
    fontFamily: "Inter"
    fontSize: 15px
    fontWeight: 500
    lineHeight: 20px
    letterSpacing: 0px
  body-md:
    fontFamily: "Inter"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  label-md:
    fontFamily: "Inter"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 16px
    letterSpacing: 0.2px
  label-sm:
    fontFamily: "Inter"
    fontSize: 11px
    fontWeight: 400
    lineHeight: 14px
    letterSpacing: 0.3px
```

## Layout & Spacing

EXPLORE uses an edge-to-edge Android Material 3 fluid layout with 20px horizontal screen margins, 48px minimum touch targets, 52px button and input heights, and a 72px bottom navigation bar. Spacing follows the 8px/12px/16px/24px/32px rhythm.

```yaml
spacing:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  page-margin: 20px
  xl: 24px
  2xl: 32px
```

## Elevation & Depth

Hierarchy is established through tonal surface stepping (`#101014` → `#19191F` → `#1E1E27` → `#22222B`) and crisp `1px` `#30303A` hairline dividers rather than heavy drop shadows. Elevated sheets and floating controls use `elevated-surface` (`#22222B`) with subtle border definition.

## Shapes

Rounded corners follow Material 3 proportions: 14px for buttons and inputs, 16px for standard cards and photo tiles, 20px for large feature cards and modal sheets, and full pills for face avatars and status chips.

```yaml
rounded:
  sm: 8px
  DEFAULT: 14px
  md: 14px
  lg: 16px
  xl: 20px
  full: 9999px
```

## Motion & Micro-interaction

Motion is calm, precise, and unhurried. Brand reveal and face-cluster transitions decelerate smoothly without bounce; micro-interactions settle within 120ms.

```yaml
motion:
  state-change:
    duration: 120ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 280ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 180ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
```

## Voice & Content Strategy

- **Tone:** Calm, intelligent, and human—never robotic or overly technical.
- **Capitalisation:** Sentence case for headings, buttons, and labels; `EXPLORE` is always uppercase as the brand wordmark.
- **Copy:** Concise and reassuring. Avoid buzzwords; let the tagline *"Every face has a place."* anchor the onboarding and splash experience.

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Chip** → `@components/chip.html` — `chip-action`, `chip-input`, `chip-with-icon`
- **Typography** → `@components/typography.html` — `typography-display`, `typography-body`, `typography-label`
