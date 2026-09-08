package com.raybotix.eventra;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.NumberFormat;
import java.util.Locale;

/** Native Eventra customer-flow prototype built with Android views. */
public class MainActivity extends Activity {
    private static final int RED = Color.rgb(230, 57, 70);
    private static final int BLACK = Color.rgb(10, 10, 11);
    private static final int INK_2 = Color.rgb(62, 62, 68);
    private static final int MUTED = Color.rgb(107, 107, 112);
    private static final int LINE = Color.rgb(229, 229, 229);
    private static final int SOFT = Color.rgb(246, 246, 246);
    private static final int WHITE = Color.rgb(250, 250, 250);

    private FrameLayout root;
    private int screen;
    private int generalQty = 2;
    private int vipQty;
    private TextView generalCount;
    private TextView vipCount;
    private TextView ticketsPrice;
    private TextView feesPrice;
    private TextView totalPrice;
    private TextView payButton;
    private ImageView featuredImage;
    private TextView featuredTitle;
    private TextView featuredMeta;
    private TextView featuredPrice;
    private EventCard activeEvent = EventCard.sample();

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Window window = getWindow();
        window.setStatusBarColor(WHITE);
        window.setNavigationBarColor(WHITE);
        window.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        root = new FrameLayout(this);
        root.setBackgroundColor(WHITE);
        setContentView(root);
        showDiscover();
    }

    private void showDiscover() {
        screen = 0;
        root.removeAllViews();
        LinearLayout page = vertical();
        page.setPadding(dp(20), dp(18), dp(20), dp(96));

        LinearLayout header = horizontal(Gravity.CENTER_VERTICAL);
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.eventra_logo);
        logo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        header.addView(logo, lp(0, 54, 1));
        TextView city = chip("●  Ahmedabad  ⌄", WHITE, BLACK);
        city.setBackground(roundRect(WHITE, LINE, 16));
        header.addView(city, lpWrap(155, 46));
        page.addView(header, lpMatch(58));

        TextView search = body("⌕   Search events & experiences", 15, MUTED);
        search.setGravity(Gravity.CENTER_VERTICAL);
        search.setPadding(dp(16), 0, dp(16), 0);
        search.setBackground(roundRect(WHITE, LINE, 16));
        page.addView(search, margin(lpMatch(48), 0, 14, 0, 14));

        LinearLayout categories = horizontal(Gravity.CENTER_VERTICAL);
        categories.addView(chip("All", RED, Color.WHITE));
        categories.addView(spacer(8, 1));
        categories.addView(chip("Garba", Color.rgb(238, 238, 238), BLACK));
        categories.addView(spacer(8, 1));
        categories.addView(chip("Music", Color.rgb(238, 238, 238), BLACK));
        categories.addView(spacer(8, 1));
        categories.addView(chip("Comedy", Color.rgb(238, 238, 238), BLACK));
        page.addView(categories, lpMatch(40));

        page.addView(title("Make tonight a memory.", 31), margin(lpMatchWrap(), 0, 16, 0, 0));
        page.addView(body("Discover events, people and brighter days\nin your city.", 16, MUTED), lpMatchWrap());

        FrameLayout featured = eventHero(R.drawable.garba_banner, "GARBA", activeEvent.title,
                activeEvent.dateAndCity(), activeEvent.priceLabel(), true);
        featured.setOnClickListener(v -> showDetails());
        page.addView(featured, margin(lpMatch(260), 0, 20, 0, 22));

        LinearLayout section = horizontal(Gravity.CENTER_VERTICAL);
        section.addView(title("Weekend picks", 24), lp(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        TextView see = body("See all  →", 14, RED);
        see.setTypeface(Typeface.DEFAULT_BOLD);
        section.addView(see);
        page.addView(section, margin(lpMatchWrap(), 0, 0, 0, 12));

        LinearLayout picks = horizontal(Gravity.TOP);
        picks.addView(smallEvent(R.drawable.music_card, "MUSIC", "Aarav Live",
                "18 Oct • Ahmedabad", "From ₹699"), lp(0, 224, 1));
        picks.addView(spacer(12, 1));
        picks.addView(smallEvent(R.drawable.comedy_card, "COMEDY", "Kunal Rao Live",
                "19 Oct • Ahmedabad", "From ₹499"), lp(0, 224, 1));
        page.addView(picks, lpMatchWrap());

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(page);
        root.addView(scroll, match());
        root.addView(bottomNav(), bottomGravity());
        loadLiveDiscovery();
    }

    private void showDetails() {
        screen = 1;
        root.removeAllViews();
        LinearLayout page = vertical();
        page.setPadding(0, 0, 0, dp(98));

        FrameLayout hero = new FrameLayout(this);
        ImageView photo = new ImageView(this);
        photo.setImageResource(R.drawable.garba_detail);
        photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hero.addView(photo, match());
        TextView back = circleButton("‹", WHITE, BLACK);
        back.setOnClickListener(v -> showDiscover());
        hero.addView(back, frame(46, 46, Gravity.TOP | Gravity.START, 16, 16));
        TextView heart = circleButton("♡", WHITE, BLACK);
        hero.addView(heart, frame(46, 46, Gravity.TOP | Gravity.END, 16, 16));
        page.addView(hero, lpMatch(340));

        LinearLayout content = vertical();
        content.setPadding(dp(22), dp(18), dp(22), dp(20));
        content.addView(title(activeEvent.title, 32));
        LinearLayout tags = horizontal(Gravity.CENTER_VERTICAL);
        tags.addView(chip(activeEvent.genre, Color.rgb(255, 225, 228), RED));
        tags.addView(spacer(8, 1));
        tags.addView(chip("Outdoors", Color.rgb(238, 238, 238), BLACK));
        content.addView(tags, margin(lpMatch(42), 0, 8, 0, 8));
        content.addView(info("▣", activeEvent.dateAndCity()));
        content.addView(info("⌖", activeEvent.venue));
        content.addView(divider(), margin(lpMatch(1), 0, 14, 0, 18));
        content.addView(title("About this event", 21));
        content.addView(body(activeEvent.summary, 15, INK_2),
                margin(lpMatchWrap(), 0, 8, 0, 18));
        content.addView(divider(), lpMatch(1));
        content.addView(title("Good to know", 21), margin(lpMatchWrap(), 0, 16, 0, 10));

        LinearLayout good = horizontal(Gravity.TOP);
        good.addView(feature("♙", "All age\ngroups welcome"), lp(0, 76, 1));
        good.addView(feature("◇", "Valid ID\nmay be required"), lp(0, 76, 1));
        good.addView(feature("☂", "Open air event\nnear riverfront"), lp(0, 76, 1));
        good.addView(feature("♢", "Food & beverages\navailable"), lp(0, 76, 1));
        content.addView(good);
        page.addView(content);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);
        root.addView(scroll, match());
        root.addView(detailsBar(), bottomGravity());
    }

    private void showBooking() {
        screen = 2;
        root.removeAllViews();
        LinearLayout page = vertical();
        page.setPadding(dp(20), dp(12), dp(20), dp(106));

        LinearLayout top = horizontal(Gravity.CENTER_VERTICAL);
        TextView back = circleButton("‹", WHITE, BLACK);
        back.setOnClickListener(v -> showDetails());
        top.addView(back, lpWrap(46, 46));
        top.addView(title("Select tickets", 24), margin(lpWrapWrap(), 8, 0, 0, 0));
        page.addView(top, lpMatch(58));

        LinearLayout summary = horizontal(Gravity.CENTER_VERTICAL);
        ImageView thumb = new ImageView(this);
        thumb.setImageResource(R.drawable.garba_banner);
        thumb.setScaleType(ImageView.ScaleType.CENTER_CROP);
        thumb.setBackground(roundRect(SOFT, 0, 12));
        thumb.setClipToOutline(true);
        summary.addView(thumb, lpWrap(96, 96));
        LinearLayout eventText = vertical();
        eventText.setPadding(dp(14), 0, 0, 0);
        eventText.addView(title(activeEvent.title, 20));
        eventText.addView(body(activeEvent.dateAndCity(), 14, MUTED));
        eventText.addView(body(activeEvent.venue, 14, MUTED));
        summary.addView(eventText, lp(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        page.addView(summary, margin(lpMatchWrap(), 0, 6, 0, 16));
        page.addView(divider(), lpMatch(1));

        page.addView(title("Select date", 19), margin(lpMatchWrap(), 0, 18, 0, 8));
        TextView date = body("▣   Sat, Oct 17, 2026                         ⌄", 15, BLACK);
        date.setGravity(Gravity.CENTER_VERTICAL);
        date.setPadding(dp(14), 0, dp(14), 0);
        date.setBackground(roundRect(WHITE, LINE, 12));
        page.addView(date, lpMatch(50));

        page.addView(title("Tickets", 19), margin(lpMatchWrap(), 0, 18, 0, 8));
        LinearLayout ticketBox = vertical();
        ticketBox.setPadding(dp(12), dp(4), dp(8), dp(4));
        ticketBox.setBackground(roundRect(WHITE, LINE, 12));
        generalCount = countText(generalQty);
        vipCount = countText(vipQty);
        ticketBox.addView(ticketRow("General entry", "Access to main grounds", 499, false, generalCount));
        ticketBox.addView(divider(), lpMatch(1));
        ticketBox.addView(ticketRow("VIP entry", "Premium viewing area\nwith lounge access", 999, true, vipCount));
        page.addView(ticketBox, lpMatchWrap());

        TextView coupon = body("◇   Apply coupon                                      ›", 15, BLACK);
        coupon.setTypeface(Typeface.DEFAULT_BOLD);
        coupon.setGravity(Gravity.CENTER_VERTICAL);
        coupon.setPadding(dp(14), 0, dp(14), 0);
        coupon.setBackground(roundRect(WHITE, LINE, 12));
        page.addView(coupon, margin(lpMatch(50), 0, 12, 0, 14));

        page.addView(title("Price details", 19));
        ticketsPrice = priceLine(page, "Tickets (2)", "₹998");
        feesPrice = priceLine(page, "Fees & taxes", "₹50");
        page.addView(divider(), margin(lpMatch(1), 0, 8, 0, 8));
        totalPrice = priceLine(page, "Total", "₹1,048");
        totalPrice.setTextSize(18);
        totalPrice.setTypeface(Typeface.DEFAULT_BOLD);

        page.addView(title("Attendee details", 19), margin(lpMatchWrap(), 0, 18, 0, 8));
        page.addView(input("Full name"), lpMatch(52));
        EditText phone = input("Mobile number");
        phone.setInputType(InputType.TYPE_CLASS_PHONE);
        page.addView(phone, margin(lpMatch(52), 0, 10, 0, 0));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);
        root.addView(scroll, match());
        payButton = button("Continue to payment • ₹1,048  →");
        payButton.setOnClickListener(v -> Toast.makeText(this,
                "Native booking UI ready. Secure payment connection is the next integration step.",
                Toast.LENGTH_LONG).show());
        root.addView(payButton, frameMatch(58, Gravity.BOTTOM, 20, 0, 20, 18));
        updateTotals();
    }

    private FrameLayout eventHero(int drawable, String tag, String name, String meta, String price, boolean bindLive) {
        FrameLayout card = new FrameLayout(this);
        card.setBackground(roundRect(BLACK, 0, 14));
        card.setClipToOutline(true);
        ImageView image = new ImageView(this);
        image.setImageResource(drawable);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        card.addView(image, match());
        View shade = new View(this);
        shade.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{Color.TRANSPARENT, Color.argb(225, 0, 0, 0)}));
        card.addView(shade, match());
        LinearLayout copy = vertical();
        copy.setPadding(dp(16), dp(16), dp(16), dp(16));
        copy.addView(chip(tag, Color.WHITE, BLACK), lpWrapWrap());
        copy.addView(new View(this), lp(1, 0, 1));
        copy.addView(whiteTitle(name, 25));
        TextView metaView = whiteBody(meta, 15);
        TextView priceView = whiteTitle(price, 17);
        copy.addView(metaView);
        copy.addView(priceView);
        card.addView(copy, match());
        TextView arrow = circleButton("→", RED, Color.WHITE);
        card.addView(arrow, frame(48, 48, Gravity.BOTTOM | Gravity.END, 14, 14));
        if (bindLive) {
            featuredImage = image;
            featuredTitle = (TextView) copy.getChildAt(2);
            featuredMeta = metaView;
            featuredPrice = priceView;
        }
        return card;
    }

    private FrameLayout smallEvent(int drawable, String tag, String name, String meta, String price) {
        return eventHero(drawable, tag, name, meta, price, false);
    }

    private void loadLiveDiscovery() {
        EventraApi.loadFeaturedEvent(new EventraApi.DiscoveryCallback() {
            @Override
            public void success(EventCard event, Bitmap banner) {
                runOnUiThread(() -> {
                    if (screen != 0) return;
                    activeEvent = event;
                    featuredTitle.setText(event.title);
                    featuredMeta.setText(event.dateAndCity());
                    featuredPrice.setText(event.priceLabel());
                    if (banner != null) featuredImage.setImageBitmap(banner);
                });
            }

            @Override
            public void error(String message) {
                // Bundled fallback content keeps the screen useful while offline.
            }
        });
    }

    private LinearLayout bottomNav() {
        LinearLayout nav = horizontal(Gravity.CENTER);
        nav.setPadding(dp(8), dp(8), dp(8), dp(8));
        nav.setBackgroundColor(Color.WHITE);
        nav.setElevation(dp(12));
        nav.addView(navItem("◆", "Home", true), lp(0, 64, 1));
        nav.addView(navItem("⌕", "Explore", false), lp(0, 64, 1));
        nav.addView(navItem("◇", "Tickets", false), lp(0, 64, 1));
        nav.addView(navItem("○", "Profile", false), lp(0, 64, 1));
        return nav;
    }

    private LinearLayout detailsBar() {
        LinearLayout bar = horizontal(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(22), dp(10), dp(22), dp(12));
        bar.setBackgroundColor(Color.WHITE);
        bar.setElevation(dp(12));
        LinearLayout price = vertical();
        price.addView(body("From", 13, MUTED));
        price.addView(title(activeEvent.priceLabel().replace("From ", ""), 25));
        bar.addView(price, lp(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        TextView button = button("Select tickets  →");
        button.setOnClickListener(v -> showBooking());
        bar.addView(button, lpWrap(200, 54));
        return bar;
    }

    private LinearLayout ticketRow(String name, String desc, int price, boolean vip, TextView count) {
        LinearLayout row = horizontal(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(10), 0, dp(10));
        LinearLayout info = vertical();
        TextView nameView = body(name, 15, BLACK);
        nameView.setTypeface(Typeface.DEFAULT_BOLD);
        info.addView(nameView);
        info.addView(body(desc, 12, MUTED));
        row.addView(info, lp(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1));
        TextView priceView = body("₹" + price, 16, BLACK);
        priceView.setTypeface(Typeface.DEFAULT_BOLD);
        row.addView(priceView, margin(lpWrapWrap(), 4, 0, 8, 0));
        TextView minus = circleButton("−", SOFT, BLACK);
        TextView plus = circleButton("+", vip ? SOFT : RED, vip ? BLACK : Color.WHITE);
        minus.setOnClickListener(v -> {
            if (vip) vipQty = Math.max(0, vipQty - 1); else generalQty = Math.max(0, generalQty - 1);
            updateTotals();
        });
        plus.setOnClickListener(v -> {
            if (vip) vipQty = Math.min(10, vipQty + 1); else generalQty = Math.min(10, generalQty + 1);
            updateTotals();
        });
        row.addView(minus, lpWrap(36, 36));
        row.addView(count, lpWrap(34, 36));
        row.addView(plus, lpWrap(36, 36));
        return row;
    }

    private void updateTotals() {
        if (generalCount == null) return;
        generalCount.setText(String.valueOf(generalQty));
        vipCount.setText(String.valueOf(vipQty));
        int qty = generalQty + vipQty;
        int tickets = generalQty * 499 + vipQty * 999;
        int fees = qty == 0 ? 0 : Math.max(25, Math.round(tickets * 0.05f));
        int total = tickets + fees;
        NumberFormat formatter = NumberFormat.getIntegerInstance(new Locale("en", "IN"));
        ticketsPrice.setText("₹" + formatter.format(tickets));
        feesPrice.setText("₹" + fees);
        totalPrice.setText("₹" + formatter.format(total));
        payButton.setText(qty == 0 ? "Select at least one ticket"
                : "Continue to payment • ₹" + formatter.format(total) + "  →");
        payButton.setEnabled(qty > 0);
        payButton.setAlpha(qty > 0 ? 1f : .45f);
    }

    private TextView priceLine(LinearLayout page, String label, String value) {
        LinearLayout row = horizontal(Gravity.CENTER_VERTICAL);
        row.addView(body(label, 15, BLACK), lp(0, 34, 1));
        TextView amount = body(value, 15, BLACK);
        row.addView(amount);
        page.addView(row, lpMatch(34));
        return amount;
    }

    private EditText input(String hint) {
        EditText input = new EditText(this);
        input.setTextSize(15);
        input.setHint(hint);
        input.setSingleLine(true);
        input.setPadding(dp(14), 0, dp(14), 0);
        input.setBackground(roundRect(Color.WHITE, LINE, 12));
        return input;
    }

    private LinearLayout info(String icon, String value) {
        LinearLayout row = horizontal(Gravity.CENTER_VERTICAL);
        TextView mark = body(icon, 21, BLACK);
        mark.setGravity(Gravity.CENTER);
        row.addView(mark, lpWrap(34, 40));
        row.addView(body(value, 15, BLACK));
        return row;
    }

    private LinearLayout feature(String icon, String value) {
        LinearLayout feature = vertical();
        feature.setGravity(Gravity.CENTER_HORIZONTAL);
        TextView symbol = body(icon, 24, BLACK);
        symbol.setGravity(Gravity.CENTER);
        feature.addView(symbol, lpMatch(30));
        TextView copy = body(value, 11, BLACK);
        copy.setGravity(Gravity.CENTER);
        feature.addView(copy, lpMatchWrap());
        return feature;
    }

    private LinearLayout navItem(String icon, String label, boolean active) {
        LinearLayout item = vertical();
        item.setGravity(Gravity.CENTER);
        TextView symbol = body(icon, 23, active ? RED : BLACK);
        symbol.setGravity(Gravity.CENTER);
        item.addView(symbol, lpMatch(31));
        TextView text = body(label, 11, active ? RED : BLACK);
        text.setGravity(Gravity.CENTER);
        if (active) text.setTypeface(Typeface.DEFAULT_BOLD);
        item.addView(text, lpMatch(20));
        return item;
    }

    private TextView title(String value, int sp) {
        TextView text = body(value, sp, BLACK);
        text.setTypeface(Typeface.create("serif", Typeface.BOLD));
        return text;
    }
    private TextView whiteTitle(String value, int sp) {
        TextView text = body(value, sp, Color.WHITE);
        text.setTypeface(Typeface.create("serif", Typeface.BOLD));
        return text;
    }
    private TextView whiteBody(String value, int sp) { return body(value, sp, Color.WHITE); }
    private TextView body(String value, int sp, int color) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(sp);
        text.setTextColor(color);
        text.setLineSpacing(0, 1.12f);
        return text;
    }
    private TextView chip(String value, int bg, int fg) {
        TextView chip = body(value, 13, fg);
        chip.setGravity(Gravity.CENTER);
        chip.setPadding(dp(15), 0, dp(15), 0);
        chip.setMinHeight(dp(34));
        chip.setBackground(roundRect(bg, 0, 22));
        return chip;
    }
    private TextView circleButton(String value, int bg, int fg) {
        TextView button = body(value, 26, fg);
        button.setGravity(Gravity.CENTER);
        button.setBackground(roundRect(bg, 0, 40));
        button.setElevation(dp(2));
        return button;
    }
    private TextView countText(int count) {
        TextView view = body(String.valueOf(count), 15, BLACK);
        view.setGravity(Gravity.CENTER);
        return view;
    }
    private TextView button(String value) {
        TextView button = body(value, 16, Color.WHITE);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setGravity(Gravity.CENTER);
        button.setBackground(roundRect(RED, 0, 12));
        return button;
    }
    private View divider() { View view = new View(this); view.setBackgroundColor(LINE); return view; }
    private View spacer(int width, int height) {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(dp(width), dp(height)));
        return view;
    }
    private LinearLayout vertical() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l; }
    private LinearLayout horizontal(int gravity) { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL); l.setGravity(gravity); return l; }
    private GradientDrawable roundRect(int fill, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(dp(radius));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }
    private FrameLayout.LayoutParams match() { return new FrameLayout.LayoutParams(-1, -1); }
    private FrameLayout.LayoutParams bottomGravity() { return new FrameLayout.LayoutParams(-1, dp(82), Gravity.BOTTOM); }
    private FrameLayout.LayoutParams frame(int w, int h, int gravity, int x, int y) {
        FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(dp(w), dp(h), gravity);
        p.setMargins(dp(x), dp(y), dp(x), dp(y));
        return p;
    }
    private FrameLayout.LayoutParams frameMatch(int h, int gravity, int l, int t, int r, int b) {
        FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(-1, dp(h), gravity);
        p.setMargins(dp(l), dp(t), dp(r), dp(b));
        return p;
    }
    private LinearLayout.LayoutParams lp(int w, int h, float weight) {
        return new LinearLayout.LayoutParams(w == 0 ? 0 : dp(w), h < 0 ? h : dp(h), weight);
    }
    private LinearLayout.LayoutParams lpWrap(int w, int h) { return new LinearLayout.LayoutParams(dp(w), dp(h)); }
    private LinearLayout.LayoutParams lpWrapWrap() { return new LinearLayout.LayoutParams(-2, -2); }
    private LinearLayout.LayoutParams lpMatch(int h) { return new LinearLayout.LayoutParams(-1, dp(h)); }
    private LinearLayout.LayoutParams lpMatchWrap() { return new LinearLayout.LayoutParams(-1, -2); }
    private LinearLayout.LayoutParams margin(LinearLayout.LayoutParams p, int l, int t, int r, int b) {
        p.setMargins(dp(l), dp(t), dp(r), dp(b));
        return p;
    }
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }

    @Override
    public void onBackPressed() {
        if (screen == 2) showDetails();
        else if (screen == 1) showDiscover();
        else super.onBackPressed();
    }
}
