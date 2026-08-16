package com.sonexchangedigital.app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import java.util.*;

public class MainActivity extends android.app.Activity {
    LinearLayout root, content;
    final int GOLD = Color.rgb(242,184,75);
    final int WHITE = Color.WHITE;
    final int MUTED = Color.rgb(167,167,167);
    final int BG = Color.rgb(9,9,9);
    final int PANEL = Color.rgb(21,21,21);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showWelcome();
    }

    TextView tv(String text, float size, int color) {
        TextView t = new TextView(this);
        t.setText(text); t.setTextSize(size); t.setTextColor(color);
        t.setPadding(0, 6, 0, 6);
        return t;
    }

    Button button(String text) {
        Button b = new Button(this);
        b.setText(text); b.setTextColor(Color.BLACK); b.setTextSize(14);
        b.setAllCaps(false); b.setBackgroundResource(com.sonexchangedigital.app.R.drawable.bg_gold_button);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 54);
        p.setMargins(0, 10, 0, 10); b.setLayoutParams(p);
        return b;
    }

    EditText input(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint); e.setHintTextColor(MUTED); e.setTextColor(WHITE);
        e.setSingleLine(true); e.setBackgroundResource(R.drawable.bg_input);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 56);
        p.setMargins(0, 8, 0, 8); e.setLayoutParams(p);
        return e;
    }

    void base() {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 18, 22, 18); root.setBackgroundColor(BG);
        setContentView(root);
    }

    void showWelcome() {
        base();
        Space top = new Space(this); root.addView(top, new LinearLayout.LayoutParams(1, 80));
        TextView logo = tv("S", 64, GOLD); logo.setGravity(Gravity.CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, 90));
        TextView title = tv("SON EXCHANGE", 25, WHITE); title.setGravity(Gravity.CENTER); root.addView(title);
        TextView sub = tv("DIGITAL", 15, GOLD); sub.setGravity(Gravity.CENTER); root.addView(sub);
        TextView tag = tv("\nEmpowering your business.\nGrowing your brand.", 17, MUTED); tag.setGravity(Gravity.CENTER);
        root.addView(tag);
        Space sp = new Space(this); root.addView(sp, new LinearLayout.LayoutParams(1, 50));
        Button start = button("Get Started"); root.addView(start);
        Button sign = button("Sign In"); sign.setBackgroundColor(Color.TRANSPARENT); sign.setTextColor(GOLD); root.addView(sign);
        start.setOnClickListener(v -> showRegister());
        sign.setOnClickListener(v -> showLogin());
    }

    void showRegister() {
        base(); root.addView(tv("Create account", 30, WHITE));
        root.addView(tv("Start managing your advertising business.", 15, MUTED));
        EditText name=input("Full name"), email=input("Email"), pass=input("Password");
        root.addView(name); root.addView(email); root.addView(pass);
        Button b=button("Create Account"); root.addView(b);
        b.setOnClickListener(v -> showHome());
        TextView back=tv("Already have an account? Sign in", 14, GOLD); back.setGravity(Gravity.CENTER);
        root.addView(back); back.setOnClickListener(v -> showLogin());
    }

    void showLogin() {
        base(); root.addView(tv("Welcome back", 30, WHITE));
        root.addView(tv("Sign in to SON EXCHANGE DIGITAL", 15, MUTED));
        root.addView(input("Email")); root.addView(input("Password"));
        Button b=button("Sign In"); root.addView(b);
        b.setOnClickListener(v -> showHome());
        TextView reg=tv("Create a new account", 14, GOLD); reg.setGravity(Gravity.CENTER);
        root.addView(reg); reg.setOnClickListener(v -> showRegister());
    }

    void showHome() {
        base();
        LinearLayout header=new LinearLayout(this); header.setGravity(Gravity.CENTER_VERTICAL);
        TextView h=tv("SON EXCHANGE\nDIGITAL", 19, WHITE); header.addView(h,new LinearLayout.LayoutParams(0,70,1));
        TextView bell=tv("●", 18, GOLD); header.addView(bell);
        root.addView(header);
        ScrollView sv=new ScrollView(this);
        content=new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL);
        content.addView(tv("Welcome back,\nBusiness Partner",22,WHITE));
        LinearLayout card=new LinearLayout(this); card.setPadding(18,18,18,18); card.setOrientation(LinearLayout.VERTICAL); card.setBackgroundResource(R.drawable.bg_panel);
        card.addView(tv("Advertising account",14,MUTED)); card.addView(tv("₦0.00",28,GOLD)); card.addView(tv("Available balance",13,MUTED));
        content.addView(card,new LinearLayout.LayoutParams(-1,130));
        content.addView(tv("\nQuick Actions",18,WHITE));
        Button order=button("＋  New Advertising Order"); content.addView(order);
        Button marketing=button("◈  Advertising Services"); content.addView(marketing);
        Button orders=button("☷  My Orders"); content.addView(orders);
        content.addView(tv("\nOverview",18,WHITE));
        content.addView(stat("Active campaigns","0"));
        content.addView(stat("Total orders","0"));
        content.addView(stat("Leads generated","0"));
        sv.addView(content); root.addView(sv,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav=new LinearLayout(this); nav.setGravity(Gravity.CENTER); nav.setPadding(0,8,0,0);
        Button home=navBtn("Home"), ord=navBtn("Orders"), profile=navBtn("Profile");
        nav.addView(home,new LinearLayout.LayoutParams(0,55,1)); nav.addView(ord,new LinearLayout.LayoutParams(0,55,1)); nav.addView(profile,new LinearLayout.LayoutParams(0,55,1));
        root.addView(nav);
        order.setOnClickListener(v->showOrder());
        marketing.setOnClickListener(v->showServices());
        orders.setOnClickListener(v->showOrders());
        ord.setOnClickListener(v->showOrders());
        profile.setOnClickListener(v->showProfile());
    }

    TextView navBtn(String s){ TextView t=tv(s,12,MUTED); t.setGravity(Gravity.CENTER); return t; }
    LinearLayout stat(String a,String b){
        LinearLayout x=new LinearLayout(this); x.setPadding(16,10,16,10); x.setBackgroundResource(R.drawable.bg_panel);
        TextView l=tv(a,14,MUTED); TextView r=tv(b,19,GOLD); x.addView(l,new LinearLayout.LayoutParams(0,52,1)); x.addView(r,new LinearLayout.LayoutParams(80,52));
        return x;
    }

    void showServices(){
        base(); root.addView(tv("Advertising Services",28,WHITE)); root.addView(tv("Choose a service for your next campaign.",15,MUTED));
        service("Social Media Advertising","Reach customers across social platforms.","From ₦5,000");
        service("Business Promotion","Promote your business to a targeted audience.","From ₦10,000");
        service("Brand Awareness","Build visibility and grow your online presence.","From ₦7,500");
        Button back=button("Back to Home"); root.addView(back); back.setOnClickListener(v->showHome());
    }
    void service(String a,String d,String price){
        LinearLayout c=new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(18,14,18,14); c.setBackgroundResource(R.drawable.bg_panel);
        c.addView(tv(a,18,WHITE)); c.addView(tv(d,14,MUTED)); c.addView(tv(price,15,GOLD));
        Button b=button("Select Service"); c.addView(b); root.addView(c,new LinearLayout.LayoutParams(-1,145));
        b.setOnClickListener(v->showOrder());
    }

    void showOrder(){
        base(); root.addView(tv("New Advertising Order",28,WHITE)); root.addView(tv("Tell us about the campaign.",15,MUTED));
        root.addView(input("Business / brand name")); root.addView(input("Campaign type"));
        root.addView(input("Target audience")); root.addView(input("Budget (₦)"));
        root.addView(input("Campaign details"));
        Button b=button("Submit Order"); root.addView(b);
        b.setOnClickListener(v->{ Toast.makeText(this,"Order submitted successfully.",Toast.LENGTH_LONG).show(); showOrders(); });
        Button back=button("Cancel"); back.setBackgroundColor(Color.TRANSPARENT); back.setTextColor(GOLD); root.addView(back); back.setOnClickListener(v->showHome());
    }

    void showOrders(){
        base(); root.addView(tv("My Orders",28,WHITE)); root.addView(tv("Track your advertising campaigns.",15,MUTED));
        LinearLayout c=new LinearLayout(this); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(18,16,18,16); c.setBackgroundResource(R.drawable.bg_panel);
        c.addView(tv("No orders yet",19,WHITE)); c.addView(tv("Your submitted advertising orders will appear here.",14,MUTED)); root.addView(c);
        Button b=button("Create Advertising Order"); root.addView(b); b.setOnClickListener(v->showOrder());
        Button h=button("Back to Home"); root.addView(h); h.setOnClickListener(v->showHome());
    }

    void showProfile(){
        base(); root.addView(tv("Profile",28,WHITE)); root.addView(tv("Account settings",15,MUTED));
        root.addView(stat("Account status","Active")); root.addView(stat("Member since","2026"));
        Button logout=button("Sign Out"); root.addView(logout); logout.setOnClickListener(v->showWelcome());
        Button h=button("Back to Home"); root.addView(h); h.setOnClickListener(v->showHome());
    }
}
