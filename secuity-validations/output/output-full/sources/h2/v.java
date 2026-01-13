package h2;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import b1.d1;
import c1.x1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final p f1435a;

    /* renamed from: b, reason: collision with root package name */
    public List f1436b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f1437c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f1438d;

    public v(p pVar) {
        super(pVar.f1412e);
        this.f1438d = new HashMap();
        this.f1435a = pVar;
    }

    public final y a(WindowInsetsAnimation windowInsetsAnimation) {
        y yVar = (y) this.f1438d.get(windowInsetsAnimation);
        if (yVar == null) {
            yVar = new y(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                yVar.f1444a = new w(windowInsetsAnimation);
            }
            this.f1438d.put(windowInsetsAnimation, yVar);
        }
        return yVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f1435a.b(a(windowInsetsAnimation));
        this.f1438d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f1435a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f1437c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f1437c = arrayList2;
            this.f1436b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationJ = x1.j(list.get(size));
            y yVarA = a(windowInsetsAnimationJ);
            yVarA.f1444a.e(windowInsetsAnimationJ.getFraction());
            this.f1437c.add(yVarA);
        }
        return this.f1435a.d(q0.b(null, windowInsets), this.f1436b).a();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        d1 d1VarE = this.f1435a.e(a(windowInsetsAnimation), new d1(bounds));
        d1VarE.getClass();
        x1.l();
        return x1.h(((c2.b) d1VarE.f334e).e(), ((c2.b) d1VarE.f335f).e());
    }
}
