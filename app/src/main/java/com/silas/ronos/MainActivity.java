package com.silas.ronos;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {

    static class AppInfo {
        final String name, symbol, blurb;
        final int bg, fg;
        AppInfo(String n, String s, int b, int f, String bl) {
            name = n; symbol = s; bg = b; fg = f; blurb = bl;
        }
    }

    // 40 Android/Google system-style pretend apps. Icons are drawn in code
    // in an Android 17 beta style (rounded squircle, themed pastel colours).
    static final AppInfo[] APPS = {
        new AppInfo("YouTube", "▶", 0xFFFF0000, 0xFFFFFFFF, "Watch pretend videos inside RON OS."),
        new AppInfo("Android System WebView Canary", "W", 0xFFFACC15, 0xFF111827, "Canary WebView info and version page."),
        new AppInfo("Chrome", "◎", 0xFFFFFFFF, 0xFF1A73E8, "Pretend web pages, tabs and bookmarks."),
        new AppInfo("Gmail", "M", 0xFFFCE8E6, 0xFFD93025, "Pretend inbox. No real mail is read."),
        new AppInfo("Drive", "△", 0xFFE8F0FE, 0xFF1A73E8, "Pretend files and folders."),
        new AppInfo("Docs", "≡", 0xFFE8F0FE, 0xFF1A73E8, "Write a pretend document."),
        new AppInfo("Sheets", "▦", 0xFFE6F4EA, 0xFF188038, "Pretend spreadsheet grid."),
        new AppInfo("Slides", "▭", 0xFFFEF7E0, 0xFFF9AB00, "Pretend presentation slides."),
        new AppInfo("Calendar", "22", 0xFFFFFFFF, 0xFF1A73E8, "System calendar with pretend events."),
        new AppInfo("Maps", "◉", 0xFFE6F4EA, 0xFF188038, "Pretend map. No location is used."),
        new AppInfo("Photos", "✿", 0xFFFFFFFF, 0xFFD93025, "Pretend photo tiles."),
        new AppInfo("Play Store", "▶", 0xFFFFFFFF, 0xFF01875F, "Pretend store shelves. Nothing downloads."),
        new AppInfo("Files", "▣", 0xFFE8F0FE, 0xFF1A73E8, "Browse pretend folders."),
        new AppInfo("Camera", "◉", 0xFF202124, 0xFFFFFFFF, "Pretend viewfinder. Real camera stays off."),
        new AppInfo("Clock", "◷", 0xFF202124, 0xFFFFFFFF, "Live clock, alarms and timer."),
        new AppInfo("Calculator", "=", 0xFFE8EAED, 0xFF202124, "A working calculator."),
        new AppInfo("Settings", "⚙", 0xFFE8EAED, 0xFF3C4043, "RON OS Beta settings and About."),
        new AppInfo("Phone", "☎", 0xFFE6F4EA, 0xFF188038, "Pretend dialler. No real calls."),
        new AppInfo("Messages", "💬", 0xFFE8F0FE, 0xFF1A73E8, "Pretend chat bubbles."),
        new AppInfo("Contacts", "☺", 0xFFE8F0FE, 0xFF1A73E8, "Pretend people list."),
        new AppInfo("Keep", "✎", 0xFFFEF7E0, 0xFFF9AB00, "Pretend notes."),
        new AppInfo("Meet", "▷", 0xFFE6F4EA, 0xFF188038, "Pretend video meeting."),
        new AppInfo("Google Play services", "▶", 0xFFFFFFFF, 0xFF5F6368, "Pretend system service info."),
        new AppInfo("Android System Intelligence", "✦", 0xFFE8F0FE, 0xFF1A73E8, "Pretend on-device intelligence info."),
        new AppInfo("Device Health Services", "♥", 0xFFFCE8E6, 0xFFD93025, "Pretend battery health info."),
        new AppInfo("Carrier Services", "≋", 0xFFE8F0FE, 0xFF1A73E8, "Pretend carrier service info."),
        new AppInfo("Private Compute Services", "⬢", 0xFFE6F4EA, 0xFF188038, "Pretend private compute info."),
        new AppInfo("SIM Toolkit", "▤", 0xFFE8EAED, 0xFF3C4043, "Pretend SIM menu."),
        new AppInfo("Wallpaper & style", "◐", 0xFFF3E8FD, 0xFF9334E6, "Pick a RON OS wallpaper."),
        new AppInfo("Accessibility", "♿", 0xFFE8F0FE, 0xFF1A73E8, "Big text and tap target options."),
        new AppInfo("Digital Wellbeing", "◔", 0xFFE6F4EA, 0xFF188038, "Pretend screen-time rings."),
        new AppInfo("Emergency info", "✚", 0xFFFCE8E6, 0xFFD93025, "Pretend emergency info card."),
        new AppInfo("Recorder", "●", 0xFFFCE8E6, 0xFFD93025, "Pretend voice recorder. Mic stays off."),
        new AppInfo("Weather", "☀", 0xFFE8F0FE, 0xFFF9AB00, "Pretend sunny forecast."),
        new AppInfo("Google", "G", 0xFFFFFFFF, 0xFF4285F4, "Pretend search home."),
        new AppInfo("Translate", "文", 0xFFE8F0FE, 0xFF1A73E8, "Pretend translations."),
        new AppInfo("Wallet", "▭", 0xFFE8F0FE, 0xFF1A73E8, "Pretend passes. No real cards."),
        new AppInfo("Home", "⌂", 0xFFE6F4EA, 0xFF188038, "Pretend smart-home controls."),
        new AppInfo("Lens", "◉", 0xFFFFFFFF, 0xFFD93025, "Pretend visual search."),
        new AppInfo("Find Hub", "◎", 0xFFE8F0FE, 0xFF188038, "Pretend device finder."),
    };

    static final int[][] WALLPAPERS = {
        {0xFF1B2A6B, 0xFF0EA5E9}, {0xFF3B0764, 0xFFDB2777},
        {0xFF064E3B, 0xFF22C55E}, {0xFF7C2D12, 0xFFF59E0B},
        {0xFF111827, 0xFF374151}, {0xFF0C4A6E, 0xFF2DD4BF},
    };
    static final String[] WALLPAPER_NAMES = {
        "RON Blue", "Beta Pink", "Mint Green", "Sunset", "Midnight", "Lagoon"
    };

    private final Handler handler = new Handler(Looper.getMainLooper());
    private FrameLayout root;
    private SharedPreferences prefs;
    private String screen = "boot";
    private AppInfo currentApp;
    private final List<AppInfo> recents = new ArrayList<>();
    private TextView clockView, statusClockView;
    private boolean ytPlaying = false;
    private String calcText = "";

    private int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    private GradientDrawable wallpaperBg() {
        int i = prefs.getInt("wallpaper", 0) % WALLPAPERS.length;
        GradientDrawable g = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{WALLPAPERS[i][0], WALLPAPERS[i][1]});
        return g;
    }

    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    private Button bigButton(String s, int bg, int fg) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(17);
        b.setTextColor(fg);
        b.setAllCaps(false);
        b.setBackground(rounded(bg, 28));
        b.setPadding(dp(18), dp(12), dp(18), dp(12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(6), dp(6), dp(6), dp(6));
        b.setLayoutParams(lp);
        return b;
    }

    private LinearLayout column(int pad) {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return l;
    }

    private ScrollView scroll(View child) {
        ScrollView s = new ScrollView(this);
        s.addView(child);
        return s;
    }

    private String timeNow() {
        return new SimpleDateFormat("HH:mm", Locale.UK).format(new Date());
    }
    private String dateNow() {
        return new SimpleDateFormat("EEEE d MMMM", Locale.UK).format(new Date());
    }

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        prefs = getSharedPreferences("ronos", MODE_PRIVATE);
        root = new FrameLayout(this);
        setContentView(root);
        showBoot();
        handler.postDelayed(this::tick, 1000);
    }

    private void tick() {
        if (clockView != null && clockView.getParent() != null) clockView.setText(timeNow());
        if (statusClockView != null && statusClockView.getParent() != null)
            statusClockView.setText(timeNow());
        handler.postDelayed(this::tick, 1000);
    }

    @Override public void onBackPressed() {
        if ("app".equals(screen) || "drawer".equals(screen)
                || "quick".equals(screen) || "recents".equals(screen)
                || "power".equals(screen)) {
            showHome();
        } else if ("home".equals(screen)) {
            showLock();
        } else {
            super.onBackPressed();
        }
    }

    private void setScreen(String name, View content, boolean nav) {
        screen = name;
        clockView = null; statusClockView = null;
        root.removeAllViews();
        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.addView(content, new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        if (nav) shell.addView(navBar());
        root.addView(shell, new FrameLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    private View navBar() {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER);
        bar.setBackgroundColor(0xCC111827);
        bar.setPadding(dp(8), dp(4), dp(8), dp(4));
        String[] labels = {"◁  Back", "○  Home", "▢  Recents"};
        for (int i = 0; i < labels.length; i++) {
            final int idx = i;
            Button b = new Button(this);
            b.setText(labels[i]);
            b.setTextSize(16);
            b.setTextColor(Color.WHITE);
            b.setAllCaps(false);
            b.setBackgroundColor(Color.TRANSPARENT);
            b.setOnClickListener(v -> {
                if (idx == 0) onBackPressed();
                else if (idx == 1) showHome();
                else showRecents();
            });
            bar.addView(b, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        return bar;
    }

    private View statusBar(boolean dark) {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(14), dp(8), dp(14), dp(4));
        int fg = dark ? Color.WHITE : 0xFF111827;
        statusClockView = text(timeNow(), 15, fg, true);
        bar.addView(statusClockView);
        TextView mid = text("   RON OS Beta", 14, fg, false);
        bar.addView(mid, new LinearLayout.LayoutParams(0,
            ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        Button qs = new Button(this);
        qs.setText("≋ 87%");
        qs.setTextColor(fg); qs.setAllCaps(false); qs.setTextSize(14);
        qs.setBackgroundColor(Color.TRANSPARENT);
        qs.setOnClickListener(v -> showQuick());
        bar.addView(qs);
        Button power = new Button(this);
        power.setText("⏻");
        power.setTextColor(fg); power.setTextSize(18);
        power.setBackgroundColor(Color.TRANSPARENT);
        power.setOnClickListener(v -> showPower());
        bar.addView(power);
        return bar;
    }

    private void showBoot() {
        LinearLayout l = column(24);
        l.setGravity(Gravity.CENTER);
        l.setBackgroundColor(0xFF0B1026);
        TextView logo = text("R", 96, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        logo.setBackground(rounded(0xFF1B2A6B, 36));
        logo.setPadding(dp(34), dp(6), dp(34), dp(14));
        l.addView(logo);
        TextView name = text("RON OS", 40, Color.WHITE, true);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, dp(18), 0, 0);
        l.addView(name);
        TextView beta = text("BETA  •  0.1-beta", 16, 0xFFFACC15, true);
        beta.setGravity(Gravity.CENTER);
        l.addView(beta);
        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(220), dp(10));
        lp.setMargins(0, dp(28), 0, dp(10));
        lp.gravity = Gravity.CENTER_HORIZONTAL;
        bar.setLayoutParams(lp);
        l.addView(bar);
        TextView hint = text("Starting RON OS Beta…", 15, 0xFFCBD5E1, false);
        hint.setGravity(Gravity.CENTER);
        l.addView(hint);
        setScreen("boot", l, false);
        final int[] p = {0};
        Runnable step = new Runnable() {
            @Override public void run() {
                p[0] += 20;
                bar.setProgress(p[0]);
                if (p[0] < 100) handler.postDelayed(this, 260);
                else if ("boot".equals(screen)) showLock();
            }
        };
        handler.postDelayed(step, 260);
    }

    private void showLock() {
        LinearLayout l = column(20);
        l.setBackground(wallpaperBg());
        l.addView(statusBar(true));
        clockView = text(timeNow(), 72, Color.WHITE, true);
        clockView.setGravity(Gravity.CENTER);
        clockView.setPadding(0, dp(36), 0, 0);
        l.addView(clockView);
        TextView date = text(dateNow(), 20, Color.WHITE, false);
        date.setGravity(Gravity.CENTER);
        l.addView(date);
        TextView notif = text("✦  RON OS Beta is ready\n▶  YouTube and WebView Canary are inside",
            16, 0xFF111827, false);
        notif.setBackground(rounded(0xE6FFFFFF, 24));
        notif.setPadding(dp(18), dp(14), dp(18), dp(14));
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        nlp.setMargins(dp(10), dp(28), dp(10), dp(10));
        notif.setLayoutParams(nlp);
        l.addView(notif);
        View spacer = new View(this);
        l.addView(spacer, new LinearLayout.LayoutParams(1, 0, 1f));
        Button unlock = bigButton("🔓  Tap to unlock", 0xFFFFFFFF, 0xFF1B2A6B);
        unlock.setOnClickListener(v -> showHome());
        l.addView(unlock);
        setScreen("lock", l, false);
    }

    private View appIcon(AppInfo app, int sizeDp) {
        LinearLayout cell = new LinearLayout(this);
        cell.setOrientation(LinearLayout.VERTICAL);
        cell.setGravity(Gravity.CENTER_HORIZONTAL);
        cell.setPadding(dp(4), dp(8), dp(4), dp(8));
        TextView icon = text(app.symbol, sizeDp / 2, app.fg, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(rounded(app.bg, 20));
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(sizeDp), dp(sizeDp)));
        cell.addView(icon);
        TextView label = text(app.name, 13, Color.WHITE, false);
        label.setGravity(Gravity.CENTER);
        label.setMaxLines(2);
        label.setPadding(dp(2), dp(5), dp(2), 0);
        cell.addView(label);
        cell.setOnClickListener(v -> openApp(app));
        return cell;
    }

    private int columns() {
        int w = (int) (getResources().getDisplayMetrics().widthPixels
            / getResources().getDisplayMetrics().density);
        return Math.max(4, Math.min(6, w / 110));
    }

    private GridLayout appGrid(List<AppInfo> apps, int iconSize) {
        GridLayout grid = new GridLayout(this);
        int cols = columns();
        grid.setColumnCount(cols);
        for (AppInfo app : apps) {
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = 0;
            lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            View cell = appIcon(app, iconSize);
            cell.setLayoutParams(lp);
            grid.addView(cell);
        }
        return grid;
    }

    private AppInfo findApp(String name) {
        for (AppInfo a : APPS) if (a.name.equals(name)) return a;
        return APPS[0];
    }

    private void showHome() {
        LinearLayout l = column(14);
        l.setBackground(wallpaperBg());
        l.addView(statusBar(true));
        clockView = text(timeNow(), 54, Color.WHITE, true);
        clockView.setPadding(dp(10), dp(8), 0, 0);
        l.addView(clockView);
        TextView date = text(dateNow() + "  •  RON OS Beta", 17, Color.WHITE, false);
        date.setPadding(dp(12), 0, 0, dp(10));
        l.addView(date);

        Button search = bigButton("🔍   Search RON OS and 40 apps", 0xFFFFFFFF, 0xFF3C4043);
        search.setGravity(Gravity.CENTER_VERTICAL);
        search.setOnClickListener(v -> showDrawer());
        l.addView(search);

        LinearLayout featured = new LinearLayout(this);
        featured.setOrientation(LinearLayout.HORIZONTAL);
        featured.setGravity(Gravity.CENTER);
        featured.addView(appIcon(findApp("YouTube"), 72),
            new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        featured.addView(appIcon(findApp("Android System WebView Canary"), 72),
            new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        l.addView(featured);

        List<AppInfo> homeApps = new ArrayList<>();
        String[] names = {"Chrome", "Gmail", "Photos", "Maps", "Play Store",
            "Files", "Clock", "Weather", "Settings", "Wallpaper & style",
            "Camera", "Keep"};
        for (String n : names) homeApps.add(findApp(n));
        l.addView(appGrid(homeApps, 58));

        View spacer = new View(this);
        l.addView(spacer, new LinearLayout.LayoutParams(1, 0, 1f));

        Button all = bigButton("∧  All apps", 0x33FFFFFF, Color.WHITE);
        all.setOnClickListener(v -> showDrawer());
        l.addView(all);

        LinearLayout dock = new LinearLayout(this);
        dock.setOrientation(LinearLayout.HORIZONTAL);
        dock.setBackground(rounded(0x40FFFFFF, 32));
        dock.setPadding(dp(8), dp(2), dp(8), dp(2));
        String[] dockNames = {"Phone", "Messages", "Chrome", "Camera"};
        for (String n : dockNames) {
            dock.addView(appIcon(findApp(n), 56),
                new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        l.addView(dock);
        setScreen("home", scroll(l), true);
    }

    private void showDrawer() {
        LinearLayout l = column(14);
        l.setBackground(wallpaperBg());
        l.addView(statusBar(true));
        TextView title = text("All apps  •  40", 28, Color.WHITE, true);
        title.setPadding(dp(8), dp(6), 0, dp(8));
        l.addView(title);
        EditText search = new EditText(this);
        search.setHint("Search apps…");
        search.setTextSize(18);
        search.setTextColor(0xFF111827);
        search.setHintTextColor(0xFF5F6368);
        search.setBackground(rounded(0xFFFFFFFF, 28));
        search.setPadding(dp(20), dp(14), dp(20), dp(14));
        l.addView(search);
        LinearLayout gridHolder = new LinearLayout(this);
        gridHolder.setOrientation(LinearLayout.VERTICAL);
        l.addView(gridHolder);
        Runnable rebuild = () -> {
            String q = search.getText().toString().trim().toLowerCase(Locale.UK);
            List<AppInfo> shown = new ArrayList<>();
            for (AppInfo a : APPS)
                if (q.isEmpty() || a.name.toLowerCase(Locale.UK).contains(q)) shown.add(a);
            gridHolder.removeAllViews();
            if (shown.isEmpty()) {
                TextView none = text("No apps found. Try YouTube or Canary.",
                    17, Color.WHITE, false);
                none.setPadding(dp(10), dp(20), dp(10), dp(20));
                gridHolder.addView(none);
            } else {
                gridHolder.addView(appGrid(shown, 58));
            }
        };
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) { rebuild.run(); }
        });
        rebuild.run();
        setScreen("drawer", scroll(l), true);
    }

    private void showQuick() {
        LinearLayout l = column(16);
        l.setBackgroundColor(0xFF111827);
        l.addView(statusBar(true));
        TextView title = text("Quick Settings", 30, Color.WHITE, true);
        title.setPadding(dp(8), dp(8), 0, dp(10));
        l.addView(title);
        String[][] tiles = {
            {"wifi", "≋  Wi-Fi"}, {"bluetooth", "ᛒ  Bluetooth"},
            {"torch", "🔦  Torch"}, {"airplane", "✈  Airplane mode"},
            {"rotate", "⟳  Auto-rotate"}, {"dnd", "☾  Do Not Disturb"},
        };
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        for (String[] tile : tiles) {
            final String key = tile[0];
            Button b = new Button(this);
            b.setAllCaps(false);
            b.setTextSize(17);
            Runnable paint = () -> {
                boolean on = prefs.getBoolean(key, key.equals("wifi") || key.equals("rotate"));
                b.setText(tile[1] + (on ? "\nOn" : "\nOff"));
                b.setTextColor(on ? 0xFF0B1026 : Color.WHITE);
                b.setBackground(rounded(on ? 0xFF7DD3FC : 0xFF374151, 28));
            };
            paint.run();
            b.setOnClickListener(v -> {
                boolean on = prefs.getBoolean(key, key.equals("wifi") || key.equals("rotate"));
                prefs.edit().putBoolean(key, !on).apply();
                paint.run();
                Toast.makeText(this, tile[1] + (!on ? " on" : " off")
                    + " (inside RON OS only)", Toast.LENGTH_SHORT).show();
            });
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = 0;
            lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            lp.setMargins(dp(6), dp(6), dp(6), dp(6));
            b.setLayoutParams(lp);
            b.setPadding(dp(14), dp(18), dp(14), dp(18));
            grid.addView(b);
        }
        l.addView(grid);
        TextView bright = text("☀  Brightness (inside RON OS)", 17, Color.WHITE, false);
        bright.setPadding(dp(8), dp(16), 0, dp(4));
        l.addView(bright);
        SeekBar seek = new SeekBar(this);
        seek.setMax(100);
        seek.setProgress(prefs.getInt("brightness", 80));
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                prefs.edit().putInt("brightness", p).apply();
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        l.addView(seek);
        Button settings = bigButton("⚙  Settings", 0xFFFFFFFF, 0xFF111827);
        settings.setOnClickListener(v -> openApp(findApp("Settings")));
        l.addView(settings);
        Button power = bigButton("⏻  Power menu", 0xFF374151, Color.WHITE);
        power.setOnClickListener(v -> showPower());
        l.addView(power);
        setScreen("quick", scroll(l), true);
    }

    private void showPower() {
        LinearLayout l = column(20);
        l.setGravity(Gravity.CENTER);
        l.setBackgroundColor(0xE6111827);
        TextView title = text("⏻  RON OS Beta", 32, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        l.addView(title);
        TextView sub = text("Your real Android stays safe underneath.",
            16, 0xFFCBD5E1, false);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0, dp(8), 0, dp(20));
        l.addView(sub);
        Button restart = bigButton("⟳  Restart RON OS", 0xFF7DD3FC, 0xFF0B1026);
        restart.setOnClickListener(v -> showBoot());
        l.addView(restart);
        Button lock = bigButton("🔒  Lock RON OS", 0xFFFFFFFF, 0xFF111827);
        lock.setOnClickListener(v -> showLock());
        l.addView(lock);
        Button exit = bigButton("⏏  Exit to Android", 0xFFFACC15, 0xFF111827);
        exit.setOnClickListener(v -> finish());
        l.addView(exit);
        Button cancel = bigButton("Cancel", 0xFF374151, Color.WHITE);
        cancel.setOnClickListener(v -> showHome());
        l.addView(cancel);
        setScreen("power", l, true);
    }

    private void showRecents() {
        LinearLayout l = column(16);
        l.setBackground(wallpaperBg());
        l.addView(statusBar(true));
        TextView title = text("Recents", 30, Color.WHITE, true);
        title.setPadding(dp(8), dp(8), 0, dp(10));
        l.addView(title);
        if (recents.isEmpty()) {
            TextView none = text("No recent apps yet.\nOpen YouTube or WebView Canary first.",
                18, Color.WHITE, false);
            none.setPadding(dp(10), dp(16), dp(10), dp(16));
            l.addView(none);
        } else {
            for (AppInfo app : recents) {
                Button b = bigButton(app.symbol + "   " + app.name, 0xE6FFFFFF, 0xFF111827);
                b.setGravity(Gravity.CENTER_VERTICAL);
                b.setOnClickListener(v -> openApp(app));
                l.addView(b);
            }
            Button clear = bigButton("Clear all", 0xFF374151, Color.WHITE);
            clear.setOnClickListener(v -> { recents.clear(); showRecents(); });
            l.addView(clear);
        }
        setScreen("recents", scroll(l), true);
    }

    private void openApp(AppInfo app) {
        currentApp = app;
        recents.remove(app);
        recents.add(0, app);
        LinearLayout l = column(16);
        l.setBackgroundColor(0xFFF8FAFC);
        LinearLayout head = new LinearLayout(this);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        TextView icon = text(app.symbol, 26, app.fg, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(rounded(app.bg, 18));
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(56), dp(56)));
        head.addView(icon);
        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(dp(12), 0, 0, 0);
        titles.addView(text(app.name, 24, 0xFF111827, true));
        titles.addView(text("RON OS Beta  •  pretend app", 14, 0xFF5F6368, false));
        head.addView(titles, new LinearLayout.LayoutParams(0,
            ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        l.addView(head);
        TextView blurb = text(app.blurb, 17, 0xFF3C4043, false);
        blurb.setPadding(dp(4), dp(14), dp(4), dp(10));
        l.addView(blurb);
        buildAppBody(l, app);
        setScreen("app", scroll(l), true);
    }

    private TextView card(String s) {
        TextView t = text(s, 17, 0xFF111827, false);
        t.setBackground(rounded(0xFFFFFFFF, 24));
        t.setPadding(dp(18), dp(16), dp(18), dp(16));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(4), dp(6), dp(4), dp(6));
        t.setLayoutParams(lp);
        return t;
    }

    private void buildAppBody(LinearLayout l, AppInfo app) {
        switch (app.name) {
            case "YouTube": {
                TextView player = text("▶", 64, Color.WHITE, true);
                player.setGravity(Gravity.CENTER);
                player.setBackground(rounded(0xFF111827, 24));
                player.setPadding(0, dp(44), 0, dp(44));
                l.addView(player);
                TextView now = text("Now playing: RON OS Beta tour (pretend)",
                    19, 0xFF111827, true);
                now.setPadding(dp(4), dp(12), dp(4), dp(6));
                l.addView(now);
                Button play = bigButton(ytPlaying ? "⏸  Pause" : "▶  Play",
                    0xFFFF0000, Color.WHITE);
                play.setOnClickListener(v -> {
                    ytPlaying = !ytPlaying;
                    play.setText(ytPlaying ? "⏸  Pause" : "▶  Play");
                    player.setText(ytPlaying ? "❚❚" : "▶");
                });
                l.addView(play);
                String[] videos = {"Android 17 beta icons tour",
                    "WebView Canary explained", "RON OS home screen tips",
                    "Tablet Desk mode fun"};
                for (String video : videos) {
                    Button b = bigButton("▶   " + video, 0xFFFFFFFF, 0xFF111827);
                    b.setGravity(Gravity.CENTER_VERTICAL);
                    b.setOnClickListener(v -> {
                        now.setText("Now playing: " + video + " (pretend)");
                        ytPlaying = true;
                        play.setText("⏸  Pause");
                        player.setText("❚❚");
                    });
                    l.addView(b);
                }
                break;
            }
            case "Android System WebView Canary": {
                l.addView(card("🟡  CANARY channel\nVersion 141.0.0.0 (pretend)\nPackage: com.google.android.webview.beta"));
                l.addView(card("This is an info page inside RON OS Beta.\nIt does not install, replace or change your real Android System WebView."));
                Button check = bigButton("Check for updates", 0xFFFACC15, 0xFF111827);
                check.setOnClickListener(v -> Toast.makeText(this,
                    "RON OS Canary is up to date (pretend)", Toast.LENGTH_SHORT).show());
                l.addView(check);
                break;
            }
            case "Settings": {
                l.addView(card("About RON OS Beta\nVersion 0.1-beta\nAndroid 17 beta style\n40 system-style apps inside\nPermissions: none"));
                Button wp = bigButton("◐  Wallpaper & style", 0xFFFFFFFF, 0xFF111827);
                wp.setOnClickListener(v -> openApp(findApp("Wallpaper & style")));
                l.addView(wp);
                Button qs = bigButton("≋  Quick Settings", 0xFFFFFFFF, 0xFF111827);
                qs.setOnClickListener(v -> showQuick());
                l.addView(qs);
                Button power = bigButton("⏻  Power menu", 0xFFFFFFFF, 0xFF111827);
                power.setOnClickListener(v -> showPower());
                l.addView(power);
                break;
            }
            case "Wallpaper & style": {
                for (int i = 0; i < WALLPAPER_NAMES.length; i++) {
                    final int idx = i;
                    Button b = bigButton("◐  " + WALLPAPER_NAMES[i]
                        + (prefs.getInt("wallpaper", 0) == i ? "   ✓" : ""),
                        WALLPAPERS[i][0], Color.WHITE);
                    b.setOnClickListener(v -> {
                        prefs.edit().putInt("wallpaper", idx).apply();
                        Toast.makeText(this, WALLPAPER_NAMES[idx]
                            + " wallpaper set", Toast.LENGTH_SHORT).show();
                        showHome();
                    });
                    l.addView(b);
                }
                break;
            }
            case "Calculator": {
                TextView display = text(calcText.isEmpty() ? "0" : calcText,
                    40, 0xFF111827, true);
                display.setGravity(Gravity.END);
                display.setBackground(rounded(0xFFFFFFFF, 24));
                display.setPadding(dp(18), dp(18), dp(18), dp(18));
                l.addView(display);
                String[][] rows = {{"7","8","9","÷"},{"4","5","6","×"},
                    {"1","2","3","-"},{"C","0","=","+"}};
                for (String[] row : rows) {
                    LinearLayout r = new LinearLayout(this);
                    r.setOrientation(LinearLayout.HORIZONTAL);
                    for (String key : row) {
                        Button b = new Button(this);
                        b.setText(key);
                        b.setTextSize(22);
                        b.setAllCaps(false);
                        b.setTextColor(0xFF111827);
                        b.setBackground(rounded(0xFFE8EAED, 24));
                        b.setOnClickListener(v -> {
                            if (key.equals("C")) calcText = "";
                            else if (key.equals("=")) calcText = evalCalc(calcText);
                            else calcText += key;
                            display.setText(calcText.isEmpty() ? "0" : calcText);
                        });
                        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                            0, dp(64), 1f);
                        lp.setMargins(dp(4), dp(4), dp(4), dp(4));
                        b.setLayoutParams(lp);
                        r.addView(b);
                    }
                    l.addView(r);
                }
                break;
            }
            case "Clock": {
                clockView = text(timeNow(), 64, 0xFF111827, true);
                clockView.setGravity(Gravity.CENTER);
                l.addView(clockView);
                TextView d = text(dateNow(), 19, 0xFF5F6368, false);
                d.setGravity(Gravity.CENTER);
                l.addView(d);
                l.addView(card("⏰  Alarm 07:30 — School day (pretend)"));
                l.addView(card("⏱  Timer ready"));
                break;
            }
            case "Weather": {
                l.addView(card("☀  18°  Sunny\nRON City (pretend)\nTomorrow: 19° and bright"));
                break;
            }
            case "Camera": {
                TextView finder = text("◉", 72, Color.WHITE, true);
                finder.setGravity(Gravity.CENTER);
                finder.setBackground(rounded(0xFF111827, 24));
                finder.setPadding(0, dp(52), 0, dp(52));
                l.addView(finder);
                Button shot = bigButton("●  Take pretend photo", 0xFF111827, Color.WHITE);
                shot.setOnClickListener(v -> Toast.makeText(this,
                    "Pretend photo saved in RON OS", Toast.LENGTH_SHORT).show());
                l.addView(shot);
                break;
            }
            case "Photos": {
                GridLayout grid = new GridLayout(this);
                grid.setColumnCount(3);
                int[] cols = {0xFFFCA5A5, 0xFFFDE68A, 0xFF86EFAC, 0xFF93C5FD,
                    0xFFC4B5FD, 0xFFF9A8D4, 0xFF67E8F9, 0xFFFDBA74, 0xFFA7F3D0};
                for (int c : cols) {
                    TextView tile = text("✿", 30, Color.WHITE, true);
                    tile.setGravity(Gravity.CENTER);
                    tile.setBackground(rounded(c, 20));
                    GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
                    lp.width = 0; lp.height = dp(96);
                    lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                    lp.setMargins(dp(5), dp(5), dp(5), dp(5));
                    tile.setLayoutParams(lp);
                    grid.addView(tile);
                }
                l.addView(grid);
                break;
            }
            case "Messages": {
                l.addView(card("Muse: RON OS Beta looks great, tech user support!"));
                l.addView(card("You: It has YouTube and WebView Canary!"));
                break;
            }
            default: {
                l.addView(card(app.symbol + "  " + app.name + " is ready inside RON OS Beta."));
                l.addView(card("Pretend screen — offline, safe, and your real Android is unchanged."));
                Button ok = bigButton("Got it", app.bg, app.fg);
                ok.setOnClickListener(v -> Toast.makeText(this,
                    app.name + " (pretend)", Toast.LENGTH_SHORT).show());
                l.addView(ok);
                break;
            }
        }
    }

    private String evalCalc(String expr) {
        try {
            String e = expr.replace("×", "*").replace("÷", "/");
            for (String op : new String[]{"+", "-", "*", "/"}) {
                int i = e.indexOf(op, 1);
                if (i > 0) {
                    double a = Double.parseDouble(e.substring(0, i));
                    double b = Double.parseDouble(e.substring(i + 1));
                    double r = op.equals("+") ? a + b : op.equals("-") ? a - b
                        : op.equals("*") ? a * b : a / b;
                    if (r == Math.floor(r) && !Double.isInfinite(r))
                        return String.valueOf((long) r);
                    return String.valueOf(Math.round(r * 100.0) / 100.0);
                }
            }
            return expr;
        } catch (Exception ex) {
            return "";
        }
    }
}
