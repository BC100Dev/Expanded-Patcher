package net.bc100dev.exppatch.app;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import net.bc100dev.exppatch.R;
import net.bc100dev.exppatch.ui.wdg.IconLabelView;

import java.util.ArrayList;

public class AppListViewAdapter extends BaseAdapter {

    private final Activity activity;
    private final ArrayList<AppItem> appList;

    public AppListViewAdapter(Activity activity, ArrayList<AppItem> appList) {
        this.activity = activity;
        this.appList = appList;
    }

    @Override
    public int getCount() {
        return appList.size();
    }

    @Override
    public Object getItem(int position) {
        return appList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = activity.getLayoutInflater();
        View view = convertView;
        if (view == null)
            view = inflater.inflate(R.layout.applist_item, null);

        ImageView icon = view.findViewById(R.id.app_item_icon);
        TextView appName = view.findViewById(R.id.app_item_text);
        TextView patchText = view.findViewById(R.id.app_item_patch_list);
        LinearLayout nwLayout = view.findViewById(R.id.app_item_new_layout);
        IconLabelView sis = view.findViewById(R.id.app_item_install_loc_type);
        return null;
    }
}
