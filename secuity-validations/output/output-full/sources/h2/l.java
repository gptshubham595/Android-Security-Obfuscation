package h2;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.example.sample.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f1401d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f1402a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f1403b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f1404c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f1402a;
        if (weakHashMap == null || !weakHashMap.containsKey(view)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewA = a(viewGroup.getChildAt(childCount));
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null || arrayList.size() - 1 < 0) {
            return null;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }
}
