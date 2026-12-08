# UI spec: design tokens and components

Designs for this app use the tokens and components below. Every name exists in `:design-system`
(package `com.example.interviewdummyshop.designsystem`), so a design that says `ShopTheme.spacing.m`
or `ShopButton` maps straight to code.

## Tokens

### Colours: `ShopTheme.colors`

| Token | Light value | Used for |
| --- | --- | --- |
| `primary` | `#155EEF` | Primary button background |
| `onPrimary` | `#FFFFFF` | Primary button label and icon |
| `primaryContainer` | `#D1E0FF` | Tonal button background, snackbar action label |
| `onPrimaryContainer` | `#00359E` | Tonal button label |
| `surface` | `#FFFFFF` | Screen and bottom bar background |
| `surfaceVariant` | `#F2F4F7` | Cards, image placeholder |
| `onSurface` | `#101828` | Main text, icons, snackbar background |
| `onSurfaceVariant` | `#475467` | Secondary text such as descriptions |
| `outline` | `#D0D5DD` | Bottom bar divider, Secondary button border |
| `badge` | `#D92D20` | Count badge background |
| `onBadge` | `#FFFFFF` | Count badge text |
| `success` | `#079455` | Positive states |

### Spacing: `ShopTheme.spacing`

| Token | Value |
| --- | --- |
| `xxs` | 2dp |
| `xs` | 4dp |
| `s` | 8dp |
| `m` | 12dp |
| `l` | 16dp |
| `xl` | 24dp |
| `xxl` | 32dp |

### Corner radius: `ShopTheme.radius`

| Token | Value |
| --- | --- |
| `s` | 8dp |
| `m` | 12dp |
| `l` | 16dp |
| `full` | 999dp |

### Text: `ShopTextStyle`, passed to `ShopText(style = …)`

| Style | Size / line height, weight | Used for |
| --- | --- | --- |
| `Headline` | 22 / 28sp, semibold | Screen-level titles, such as a product name on its detail screen |
| `Title` | 16 / 24sp, semibold | Top bar title, product title in the list |
| `Body` | 14 / 20sp, regular | Descriptions, snackbar message |
| `Caption` | 12 / 16sp, regular | Badge count |
| `Label` | 14 / 20sp, medium | Button labels |
| `Price` | 20 / 28sp, bold | Price |

## Components

| Component | What it gives you |
| --- | --- |
| `ShopScaffold(title, onBack, actions, bottomBar, snackbarHostState, content)` | Top bar, optional bottom bar and snackbar host |
| `ShopIconButton(icon, contentDescription, onClick)` | A 48dp top bar icon button |
| `ShopIcon.Back`, `.Refresh`, `.Cart`, `.Add`, `.Delete` | Icons |
| `ShopBadge(count) { … }` | A `badge` / `onBadge` count on top of its content. Hidden at 0, shows "99+" above 99 |
| `ShopButton(text, onClick, style, leadingIcon, enabled)` | A 48dp button with `radius.m` corners and a `Label` label |
| `ShopButtonStyle.Primary`, `.Tonal`, `.Secondary` | Button styles |
| `ShopBottomBar { … }` | A bar pinned above the navigation bar: `surface` background, `outline` top divider, `spacing.l` horizontal and `spacing.m` vertical padding, `spacing.m` between items. Pass it to `ShopScaffold(bottomBar = …)` |
| `rememberShopSnackbarHostState()` and `ShopSnackbarHostState.show(message, actionLabel): Boolean` | Snackbars. `show` returns true when the action was tapped |
| `ShopCard`, `ShopText`, `ShopLoading`, `ShopRefreshIndicator`, `ShopErrorMessage` | Already used by the existing screens |

## Rules

- Use the tokens above. Don't hard-code colours or dp values that have a token.
- Don't import Material3 in a feature module. If you need something the design system lacks, add it to
  `:design-system`.
