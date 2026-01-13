package u1;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.WeakHashMap;
import n1.d;
import n1.i;
import n1.r2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final WeakHashMap f5133a = new WeakHashMap();

    /* renamed from: b, reason: collision with root package name */
    private final WeakHashMap f5134b = new WeakHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final WeakHashMap f5135c = new WeakHashMap();

    public final ClickableSpan a(d.c cVar) {
        WeakHashMap weakHashMap = this.f5135c;
        Object lVar = weakHashMap.get(cVar);
        if (lVar == null) {
            lVar = new l((n1.i) cVar.g());
            weakHashMap.put(cVar, lVar);
        }
        return (ClickableSpan) lVar;
    }

    public final URLSpan b(d.c cVar) {
        WeakHashMap weakHashMap = this.f5134b;
        Object uRLSpan = weakHashMap.get(cVar);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(((i.b) cVar.g()).c());
            weakHashMap.put(cVar, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }

    public final URLSpan c(r2 r2Var) {
        WeakHashMap weakHashMap = this.f5133a;
        Object uRLSpan = weakHashMap.get(r2Var);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(r2Var.a());
            weakHashMap.put(r2Var, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }
}
