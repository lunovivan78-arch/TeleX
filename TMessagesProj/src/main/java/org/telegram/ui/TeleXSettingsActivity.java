
package org.telegram.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public class TeleXSettingsActivity extends BaseFragment {

    @Override
    public View createView(Context context) {

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle("TeleX");

        actionBar.setActionBarMenuOnItemClick(
            new ActionBar.ActionBarMenuOnItemClick() {
                @Override
                public void onItemClick(int id) {
                    if (id == -1) {
                        finishFragment();
                    }
                }
            }
        );

        FrameLayout content = new FrameLayout(context);
        content.setBackgroundColor(
            Theme.getColor(Theme.key_windowBackgroundGray)
        );

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(
            AndroidUtilities.dp(20),
            AndroidUtilities.dp(30),
            AndroidUtilities.dp(20),
            AndroidUtilities.dp(20)
        );

        TextView title = new TextView(context);
        title.setText("Ласкаво просимо до TeleX!");
        title.setTextSize(20);
        title.setTextColor(
            Theme.getColor(Theme.key_windowBackgroundWhiteBlackText)
        );

        layout.addView(
            title,
            LayoutHelper.createLinear(
                LayoutHelper.MATCH_PARENT,
                LayoutHelper.WRAP_CONTENT
            )
        );

        TextView description = new TextView(context);
        description.setText("Тут будуть налаштування та функції мода TeleX.");
        description.setTextSize(15);
        description.setTextColor(
            Theme.getColor(Theme.key_windowBackgroundWhiteGrayText)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        params.topMargin = AndroidUtilities.dp(12);

        layout.addView(description, params);

        content.addView(
            layout,
            LayoutHelper.createFrame(
                LayoutHelper.MATCH_PARENT,
                LayoutHelper.WRAP_CONTENT
            )
        );

        fragmentView = content;
        return fragmentView;
    }
}
