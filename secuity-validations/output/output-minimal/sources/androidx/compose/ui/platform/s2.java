package androidx.compose.ui.platform;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k1.f;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s2 {
    public static final q2 a(List list, int i5) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((q2) list.get(i6)).d() == i5) {
                return (q2) list.get(i6);
            }
        }
        return null;
    }

    public static final Float b(k1.k kVar) {
        u3.l lVar;
        ArrayList arrayList = new ArrayList();
        k1.a aVar = (k1.a) k1.l.a(kVar, k1.j.f3109a.h());
        if (aVar == null || (lVar = (u3.l) aVar.a()) == null || !((Boolean) lVar.i(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final n1.k2 c(k1.k kVar) {
        u3.l lVar;
        ArrayList arrayList = new ArrayList();
        k1.a aVar = (k1.a) k1.l.a(kVar, k1.j.f3109a.i());
        if (aVar == null || (lVar = (u3.l) aVar.a()) == null || !((Boolean) lVar.i(arrayList)).booleanValue()) {
            return null;
        }
        return (n1.k2) arrayList.get(0);
    }

    public static final View d(v0 v0Var, int i5) {
        Object next;
        Iterator<T> it = v0Var.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((d1.g0) ((Map.Entry) next).getKey()).y() == i5) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            e.b.a(entry.getValue());
        }
        return null;
    }

    public static final String e(int i5) {
        f.a aVar = k1.f.f3086b;
        if (k1.f.m(i5, aVar.a())) {
            return "android.widget.Button";
        }
        if (k1.f.m(i5, aVar.c())) {
            return "android.widget.CheckBox";
        }
        if (k1.f.m(i5, aVar.f())) {
            return "android.widget.RadioButton";
        }
        if (k1.f.m(i5, aVar.e())) {
            return "android.widget.ImageView";
        }
        if (k1.f.m(i5, aVar.d())) {
            return "android.widget.Spinner";
        }
        if (k1.f.m(i5, aVar.i())) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
