package com.darkmode099.fulusi;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String PREFS_NAME = "FulusiPrefs";
    private static final String[] SECTIONS = {
        "المولد",
        "الكهرباء",
        "الجمعيات",
        "الأقساط"
    };
    private static final String[] SECTION_KEYS = {
        "generator",
        "electricity",
        "associations",
        "installments"
    };

    private SharedPreferences prefs;
    private int currentIndex = 0;

    private TextView tvTotalBalance;
    private TextView tvSectionTitle;
    private TextView tvSectionBalance;
    private TextView tvSectionLog;
    private EditText etAmount;
    private EditText etNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(36, 48, 36, 48);

        GradientDrawable bgGradient = new GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            new int[] { Color.parseColor("#0B2545"), Color.parseColor("#134074"), Color.parseColor("#1D6FA5") }
        );
        root.setBackground(bgGradient);

        TextView tvAppHeader = new TextView(this);
        tvAppHeader.setText("فلوسي");
        tvAppHeader.setTextColor(Color.WHITE);
        tvAppHeader.setTextSize(30f);
        tvAppHeader.setTypeface(Typeface.DEFAULT_BOLD);
        tvAppHeader.setGravity(Gravity.CENTER);
        tvAppHeader.setPadding(0, 0, 0, 12);
        root.addView(tvAppHeader);

        tvTotalBalance = new TextView(this);
        tvTotalBalance.setTextColor(Color.parseColor("#CBEEFF"));
        tvTotalBalance.setTextSize(18f);
        tvTotalBalance.setTypeface(Typeface.DEFAULT_BOLD);
        tvTotalBalance.setGravity(Gravity.CENTER);
        tvTotalBalance.setPadding(0, 0, 0, 28);
        root.addView(tvTotalBalance);

        LinearLayout tabsRow1 = new LinearLayout(this);
        tabsRow1.setOrientation(LinearLayout.HORIZONTAL);
        tabsRow1.setGravity(Gravity.CENTER);

        LinearLayout tabsRow2 = new LinearLayout(this);
        tabsRow2.setOrientation(LinearLayout.HORIZONTAL);
        tabsRow2.setGravity(Gravity.CENTER);
        tabsRow2.setPadding(0, 12, 0, 24);

        for (int i = 0; i < SECTIONS.length; i++) {
            final int idx = i;
            Button tabBtn = new Button(this);
            tabBtn.setText(SECTIONS[i]);
            tabBtn.setTextColor(Color.WHITE);
            tabBtn.setTextSize(15f);
            tabBtn.setTypeface(Typeface.DEFAULT_BOLD);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            params.setMargins(8, 0, 8, 0);
            tabBtn.setLayoutParams(params);
            tabBtn.setBackgroundColor(Color.parseColor("#275DAD"));

            tabBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    currentIndex = idx;
                    refreshUI();
                }
            });

            if (i < 2) {
                tabsRow1.addView(tabBtn);
            } else {
                tabsRow2.addView(tabBtn);
            }
        }
        root.addView(tabsRow1);
        root.addView(tabsRow2);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(28, 28, 28, 28);

        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(Color.parseColor("#163A63"));
        cardBg.setCornerRadius(28f);
        cardBg.setStroke(2, Color.parseColor("#7CC6FE"));
        card.setBackground(cardBg);

        tvSectionTitle = new TextView(this);
        tvSectionTitle.setTextColor(Color.WHITE);
        tvSectionTitle.setTextSize(22f);
        tvSectionTitle.setTypeface(Typeface.DEFAULT_BOLD);
        tvSectionTitle.setGravity(Gravity.RIGHT);
        card.addView(tvSectionTitle);

        tvSectionBalance = new TextView(this);
        tvSectionBalance.setTextColor(Color.parseColor("#90E0EF"));
        tvSectionBalance.setTextSize(18f);
        tvSectionBalance.setGravity(Gravity.RIGHT);
        tvSectionBalance.setPadding(0, 8, 0, 20);
        card.addView(tvSectionBalance);

        etAmount = new EditText(this);
        etAmount.setHint("المبلغ (IQD)");
        etAmount.setHintTextColor(Color.parseColor("#A8DADC"));
        etAmount.setTextColor(Color.WHITE);
        etAmount.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        etAmount.setBackgroundColor(Color.parseColor("#0F294A"));
        etAmount.setPadding(20, 18, 20, 18);
        card.addView(etAmount);

        View spacer1 = new View(this);
        spacer1.setLayoutParams(new LinearLayout.LayoutLayoutParams(1, 14));
        card.addView(spacer1);

        etNote = new EditText(this);
        etNote.setHint("ملاحظة أو تفصيل");
        etNote.setHintTextColor(Color.parseColor("#A8DADC"));
        etNote.setTextColor(Color.WHITE);
        etNote.setBackgroundColor(Color.parseColor("#0F294A"));
        etNote.setPadding(20, 18, 20, 18);
        card.addView(etNote);

        LinearLayout actionsRow = new LinearLayout(this);
        actionsRow.setOrientation(LinearLayout.HORIZONTAL);
        actionsRow.setPadding(0, 20, 0, 20);

        Button btnAdd = new Button(this);
        btnAdd.setText("إضافة");
        btnAdd.setTextColor(Color.WHITE);
        btnAdd.setBackgroundColor(Color.parseColor("#0096C7"));
        LinearLayout.LayoutParams addParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        addParams.setMargins(0, 0, 10, 0);
        btnAdd.setLayoutParams(addParams);

        Button btnDeduct = new Button(this);
        btnDeduct.setText("خصم");
        btnDeduct.setTextColor(Color.WHITE);
        btnDeduct.setBackgroundColor(Color.parseColor("#1D3557"));
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        subParams.setMargins(10, 0, 0, 0);
        btnDeduct.setLayoutParams(subParams);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordTransaction(true);
            }
        });

        btnDeduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recordTransaction(false);
            }
        });

        actionsRow.addView(btnAdd);
        actionsRow.addView(btnDeduct);
        card.addView(actionsRow);

        ScrollView logScroll = new ScrollView(this);
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            0,
            1f
        );
        logScroll.setLayoutParams(scrollParams);

        tvSectionLog = new TextView(this);
        tvSectionLog.setTextColor(Color.parseColor("#E0FBFC"));
        tvSectionLog.setTextSize(15f);
        tvSectionLog.setGravity(Gravity.RIGHT);
        tvSectionLog.setPadding(8, 8, 8, 8);
        logScroll.addView(tvSectionLog);

        card.addView(logScroll);
        root.addView(card);

        setContentView(root);
        refreshUI();
    }

    private void recordTransaction(boolean isAddition) {
        String rawAmount = etAmount.getText().toString().trim();
        if (rawAmount.isEmpty()) {
            Toast.makeText(this, "أدخل المبلغ أولاً", Toast.LENGTH_SHORT).show();
            return;
        }

        double value;
        try {
            value = Double.parseDouble(rawAmount);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "صيغة المبلغ غير صحيحة", Toast.LENGTH_SHORT).show();
            return;
        }

        if (value <= 0) {
            Toast.makeText(this, "يجب أن يكون المبلغ أكبر من صفر", Toast.LENGTH_SHORT).show();
            return;
        }

        String note = etNote.getText().toString().trim();
        if (note.isEmpty()) {
            note = isAddition ? "إيداع" : "صرف";
        }

        String key = SECTION_KEYS[currentIndex];
        float currentBal = prefs.getFloat("bal_" + key, 0f);
        double updatedBal = isAddition ? (currentBal + value) : (currentBal - value);

        String existingLog = prefs.getString("log_" + key, "");
        String sign = isAddition ? "+" : "-";
        String entry = sign + formatNumber(value) + " IQD — " + note;
        String newLog = entry + (existingLog.isEmpty() ? "" : "\n" + existingLog);

        prefs.edit()
            .putFloat("bal_" + key, (float) updatedBal)
            .putString("log_" + key, newLog)
            .apply();

        etAmount.setText("");
        etNote.setText("");
        refreshUI();
    }

    private void refreshUI() {
        double grandTotal = 0;
        for (String key : SECTION_KEYS) {
            grandTotal += prefs.getFloat("bal_" + key, 0f);
        }
        tvTotalBalance.setText("إجمالي الرصيد: " + formatNumber(grandTotal) + " IQD");

        String key = SECTION_KEYS[currentIndex];
        double secBal = prefs.getFloat("bal_" + key, 0f);
        String secLog = prefs.getString("log_" + key, "لا توجد عمليات مسجلة بعد.");

        tvSectionTitle.setText(SECTIONS[currentIndex]);
        tvSectionBalance.setText("رصيد القسم: " + formatNumber(secBal) + " IQD");
        tvSectionLog.setText(secLog);
    }

    private String formatNumber(double num) {
        if (num == (long) num) {
            return String.format("%,d", (long) num);
        }
        return String.format("%,.2f", num);
    }
}
