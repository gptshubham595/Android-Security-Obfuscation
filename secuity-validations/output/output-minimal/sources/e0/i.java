package e0;

import u3.l;
import u3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final f f1912a = e(new p() { // from class: e0.g
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return i.c((j) obj, obj2);
        }
    }, new l() { // from class: e0.h
        @Override // u3.l
        public final Object i(Object obj) {
            return i.d(obj);
        }
    });

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f1913a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f1914b;

        a(p pVar, l lVar) {
            this.f1913a = pVar;
            this.f1914b = lVar;
        }

        @Override // e0.f
        public Object a(Object obj) {
            return this.f1914b.i(obj);
        }

        @Override // e0.f
        public Object b(j jVar, Object obj) {
            return this.f1913a.f(jVar, obj);
        }
    }

    public static final f e(p pVar, l lVar) {
        return new a(pVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(j jVar, Object obj) {
        return obj;
    }
}
