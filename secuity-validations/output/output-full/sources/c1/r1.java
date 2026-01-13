package c1;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r1 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final i.f0 f812a;

    /* renamed from: b, reason: collision with root package name */
    public final i.g0 f813b;

    /* renamed from: c, reason: collision with root package name */
    public final i.f0 f814c;

    /* renamed from: d, reason: collision with root package name */
    public final i.a0 f815d;

    public r1(q1 q1Var) {
        long[] jArr = i.m0.f1552a;
        this.f812a = new i.f0();
        int i4 = i.n0.f1554a;
        this.f813b = new i.g0();
        this.f814c = new i.f0();
        i.a0 a0Var = i.j0.f1541a;
        this.f815d = new i.a0();
    }

    public final void a(ArrayList arrayList, ViewGroup viewGroup) {
        i.a0 a0Var;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            a0Var = this.f815d;
            if (i4 >= size) {
                break;
            }
            a0Var.h(i4, (View) arrayList.get(i4));
            i4++;
        }
        int size2 = arrayList.size() - 1;
        i.g0 g0Var = this.f813b;
        i.f0 f0Var = this.f812a;
        if (size2 >= 0) {
            while (true) {
                int i5 = size2 - 1;
                View view = (View) arrayList.get(size2);
                int nextFocusForwardId = view.getNextFocusForwardId();
                View viewB = (nextFocusForwardId == 0 || nextFocusForwardId == -1) ? null : k0.b(view, viewGroup, 2);
                if (viewB != null && a0Var.d(viewB) >= 0) {
                    f0Var.l(view, viewB);
                    g0Var.a(viewB);
                }
                if (i5 < 0) {
                    break;
                } else {
                    size2 = i5;
                }
            }
        }
        int size3 = arrayList.size() - 1;
        if (size3 < 0) {
            return;
        }
        while (true) {
            int i6 = size3 - 1;
            View view2 = (View) arrayList.get(size3);
            if (((View) f0Var.g(view2)) != null && !g0Var.c(view2)) {
                View view3 = view2;
                while (view2 != null) {
                    i.f0 f0Var2 = this.f814c;
                    View view4 = (View) f0Var2.g(view2);
                    if (view4 != null) {
                        if (view4 == view3) {
                            break;
                        }
                        view2 = view3;
                        view3 = view4;
                    }
                    f0Var2.l(view2, view3);
                    view2 = (View) f0Var.g(view2);
                }
            }
            if (i6 < 0) {
                return;
            } else {
                size3 = i6;
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        View view = (View) obj;
        View view2 = (View) obj2;
        if (view == view2) {
            return 0;
        }
        if (view == null) {
            return -1;
        }
        if (view2 == null) {
            return 1;
        }
        i.f0 f0Var = this.f814c;
        View view3 = (View) f0Var.g(view);
        View view4 = (View) f0Var.g(view2);
        if (view3 == view4 && view3 != null) {
            if (view == view3) {
                return -1;
            }
            return (view2 == view3 || this.f812a.g(view) == null) ? 1 : -1;
        }
        if (view3 != null) {
            view = view3;
        }
        if (view4 != null) {
            view2 = view4;
        }
        if (view3 == null && view4 == null) {
            return 0;
        }
        i.a0 a0Var = this.f815d;
        return a0Var.e(view) < a0Var.e(view2) ? -1 : 1;
    }
}
