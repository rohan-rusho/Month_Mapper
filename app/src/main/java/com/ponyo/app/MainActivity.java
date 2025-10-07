package com.ponyo.app;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.GridLayout;
import android.view.View;
import android.graphics.Color;
import android.view.Gravity;
import android.util.TypedValue;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView appTitle, textMonthLabel, textYearLabel, textCalendarHeader;
    private Spinner spinnerMonth, spinnerYear;
    private Button btnShowCalendar;
    private GridLayout calendarGrid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        appTitle          = findViewById(R.id.appTitle);
        textMonthLabel    = findViewById(R.id.textMonthLabel);
        textYearLabel     = findViewById(R.id.textYearLabel);
        spinnerMonth      = findViewById(R.id.spinnerMonth);
        spinnerYear       = findViewById(R.id.spinnerYear);
        btnShowCalendar   = findViewById(R.id.btnShowCalendar);
        textCalendarHeader= findViewById(R.id.textCalendarHeader);
        calendarGrid      = findViewById(R.id.calendarGrid);

        // Set up Month Spinner
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, months);
        spinnerMonth.setAdapter(monthAdapter);

        // Set up Year Spinner (current year +/- 20 years)
        int thisYear = Calendar.getInstance().get(Calendar.YEAR);
        String[] years = new String[41];
        for (int i = 0; i < years.length; i++) {
            years[i] = String.valueOf(thisYear - 20 + i);
        }
        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, years);
        spinnerYear.setAdapter(yearAdapter);
        spinnerYear.setSelection(20); // current year

        btnShowCalendar.setOnClickListener(v -> showCalendar());
        showCalendar(); // show current month/year on start
    }

    private void showCalendar() {
        int month = spinnerMonth.getSelectedItemPosition();
        int year = Integer.parseInt(spinnerYear.getSelectedItem().toString());
        textCalendarHeader.setText(
                spinnerMonth.getSelectedItem().toString() + " " + year
        );

        calendarGrid.removeAllViews();

        // Weekdays Header
        String[] daysHeader = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (String day : daysHeader) {
            TextView tv = new TextView(this);
            tv.setText(day);
            tv.setTextSize(14); // smaller text
            tv.setTextColor(Color.parseColor("#FFD700")); // Gold for header
            tv.setGravity(Gravity.CENTER);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            lp.height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            tv.setLayoutParams(lp);
            tv.setBackgroundColor(Color.TRANSPARENT);
            calendarGrid.addView(tv);
        }

        // Get first day of month
        Calendar cal = Calendar.getInstance();
        cal.set(year, month, 1);
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1; // 0=Sun, 6=Sat
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        // Fill empty cells before first day
        for (int i = 0; i < firstDayOfWeek; i++) {
            TextView empty = new TextView(this);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            lp.height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            empty.setLayoutParams(lp);
            empty.setText("");
            calendarGrid.addView(empty);
        }

        // Fill days
        for (int day = 1; day <= daysInMonth; day++) {
            TextView tv = new TextView(this);
            tv.setText(String.valueOf(day));
            tv.setTextSize(14); // smaller text
            tv.setTextColor(Color.parseColor("#FFD700")); // Gold for day numbers
            tv.setGravity(Gravity.CENTER);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            lp.height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            tv.setLayoutParams(lp);
            tv.setBackgroundResource(R.drawable.rounded_day); // Only border, no fill
            calendarGrid.addView(tv);
        }

        // Fill remaining empty boxes for a complete grid (6 rows)
        int totalCells = firstDayOfWeek + daysInMonth;
        int remaining = 7 * 6 - totalCells;
        for (int i = 0; i < remaining; i++) {
            TextView empty = new TextView(this);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            lp.height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 38, getResources().getDisplayMetrics());
            empty.setLayoutParams(lp);
            empty.setText("");
            calendarGrid.addView(empty);
        }
    }
}