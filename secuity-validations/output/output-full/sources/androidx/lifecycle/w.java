package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f232a;

    /* renamed from: b, reason: collision with root package name */
    public h.a f233b;

    /* renamed from: c, reason: collision with root package name */
    public p f234c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f235d;

    /* renamed from: e, reason: collision with root package name */
    public int f236e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f237f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f238g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f239h;

    /* renamed from: i, reason: collision with root package name */
    public final z3.b0 f240i;

    public w(u uVar) {
        new AtomicReference(null);
        this.f232a = true;
        this.f233b = new h.a();
        p pVar = p.f217e;
        this.f234c = pVar;
        this.f239h = new ArrayList();
        this.f235d = new WeakReference(uVar);
        this.f240i = z3.s.a(pVar);
    }

    public final void a(t tVar) {
        s hVar;
        v vVar;
        u uVar;
        p3.g.e(tVar, "observer");
        c("addObserver");
        p pVar = this.f234c;
        p pVar2 = p.f216d;
        if (pVar != pVar2) {
            pVar2 = p.f217e;
        }
        v vVar2 = new v();
        HashMap map = x.f241a;
        boolean z4 = tVar instanceof s;
        boolean z5 = tVar instanceof f;
        if (z4 && z5) {
            hVar = new h((f) tVar, (s) tVar);
        } else if (z5) {
            hVar = new h((f) tVar, (s) null);
        } else if (z4) {
            hVar = (s) tVar;
        } else {
            Class<?> cls = tVar.getClass();
            if (x.c(cls) == 2) {
                Object obj = x.f242b.get(cls);
                p3.g.b(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    x.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                int size = list.size();
                j[] jVarArr = new j[size];
                if (size > 0) {
                    x.a((Constructor) list.get(0), tVar);
                    throw null;
                }
                hVar = new e(i, jVarArr);
            } else {
                hVar = new h(tVar);
            }
        }
        vVar2.f231b = hVar;
        vVar2.f230a = pVar2;
        h.a aVar = this.f233b;
        h.c cVar = (h.c) aVar.f1322h.get(tVar);
        if (cVar != null) {
            vVar = cVar.f1327e;
        } else {
            HashMap map2 = aVar.f1322h;
            h.c cVar2 = new h.c(tVar, vVar2);
            aVar.f1321g++;
            h.c cVar3 = aVar.f1319e;
            if (cVar3 == null) {
                aVar.f1318d = cVar2;
                aVar.f1319e = cVar2;
            } else {
                cVar3.f1328f = cVar2;
                cVar2.f1329g = cVar3;
                aVar.f1319e = cVar2;
            }
            map2.put(tVar, cVar2);
            vVar = null;
        }
        if (vVar == null && (uVar = (u) this.f235d.get()) != null) {
            i = (this.f236e != 0 || this.f237f) ? 1 : 0;
            p pVarB = b(tVar);
            this.f236e++;
            while (vVar2.f230a.compareTo(pVarB) < 0 && this.f233b.f1322h.containsKey(tVar)) {
                p pVar3 = vVar2.f230a;
                ArrayList arrayList = this.f239h;
                arrayList.add(pVar3);
                m mVar = o.Companion;
                p pVar4 = vVar2.f230a;
                mVar.getClass();
                p3.g.e(pVar4, "state");
                int iOrdinal = pVar4.ordinal();
                o oVar = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : o.ON_RESUME : o.ON_START : o.ON_CREATE;
                if (oVar == null) {
                    throw new IllegalStateException("no event up from " + vVar2.f230a);
                }
                vVar2.a(uVar, oVar);
                arrayList.remove(arrayList.size() - 1);
                pVarB = b(tVar);
            }
            if (i == 0) {
                g();
            }
            this.f236e--;
        }
    }

    public final p b(t tVar) {
        HashMap map = this.f233b.f1322h;
        h.c cVar = map.containsKey(tVar) ? ((h.c) map.get(tVar)).f1329g : null;
        p pVar = cVar != null ? cVar.f1327e.f230a : null;
        ArrayList arrayList = this.f239h;
        p pVar2 = arrayList.isEmpty() ? null : (p) arrayList.get(arrayList.size() - 1);
        p pVar3 = this.f234c;
        p3.g.e(pVar3, "state1");
        if (pVar == null || pVar.compareTo(pVar3) >= 0) {
            pVar = pVar3;
        }
        return (pVar2 == null || pVar2.compareTo(pVar) >= 0) ? pVar : pVar2;
    }

    public final void c(String str) {
        g.a aVar;
        if (this.f232a) {
            if (g.a.f1299b != null) {
                aVar = g.a.f1299b;
            } else {
                synchronized (g.a.class) {
                    try {
                        if (g.a.f1299b == null) {
                            g.a.f1299b = new g.a(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = g.a.f1299b;
            }
            ((g.a) aVar.f1300a).getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
        }
    }

    public final void d(o oVar) {
        p3.g.e(oVar, "event");
        c("handleLifecycleEvent");
        e(oVar.a());
    }

    public final void e(p pVar) {
        if (this.f234c == pVar) {
            return;
        }
        u uVar = (u) this.f235d.get();
        p pVar2 = this.f234c;
        p3.g.e(pVar2, "current");
        p pVar3 = p.f217e;
        p pVar4 = p.f216d;
        if (pVar2 == pVar3 && pVar == pVar4) {
            throw new IllegalStateException(("State must be at least '" + p.f218f + "' to be moved to '" + pVar + "' in component " + uVar).toString());
        }
        if (pVar2 == pVar4 && pVar2 != pVar) {
            throw new IllegalStateException(("State is '" + pVar4 + "' and cannot be moved to `" + pVar + "` in component " + uVar).toString());
        }
        this.f234c = pVar;
        if (this.f237f || this.f236e != 0) {
            this.f238g = true;
            return;
        }
        this.f237f = true;
        g();
        this.f237f = false;
        if (this.f234c == pVar4) {
            this.f233b = new h.a();
        }
    }

    public final void f(t tVar) {
        p3.g.e(tVar, "observer");
        c("removeObserver");
        h.a aVar = this.f233b;
        WeakHashMap weakHashMap = aVar.f1320f;
        HashMap map = aVar.f1322h;
        h.c cVar = (h.c) map.get(tVar);
        if (cVar != null) {
            aVar.f1321g--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((h.e) it.next()).a(cVar);
                }
            }
            h.c cVar2 = cVar.f1329g;
            if (cVar2 != null) {
                cVar2.f1328f = cVar.f1328f;
            } else {
                aVar.f1318d = cVar.f1328f;
            }
            h.c cVar3 = cVar.f1328f;
            if (cVar3 != null) {
                cVar3.f1329g = cVar2;
            } else {
                aVar.f1319e = cVar2;
            }
            cVar.f1328f = null;
            cVar.f1329g = null;
        }
        map.remove(tVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        r12.f238g = false;
        r0 = r12.f234c;
        r1 = r12.f240i;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        r0 = a4.c.f64b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        r1.i(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.w.g():void");
    }
}
