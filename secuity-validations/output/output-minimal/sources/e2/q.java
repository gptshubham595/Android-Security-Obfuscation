package e2;

import android.content.Context;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import h2.f;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f1936a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    class a implements b {
        a() {
        }

        @Override // e2.q.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(f.b bVar) {
            return bVar.g();
        }

        @Override // e2.q.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(f.b bVar) {
            return bVar.h();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    q() {
    }

    private static Object c(Object[] objArr, int i5, b bVar) {
        return d(objArr, (i5 & 1) == 0 ? 400 : 700, (i5 & 2) != 0, bVar);
    }

    private static Object d(Object[] objArr, int i5, boolean z4, b bVar) {
        Object obj = null;
        int i6 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(bVar.a(obj2) - i5) * 2) + (bVar.b(obj2) == z4 ? 0 : 1);
            if (obj == null || i6 > iAbs) {
                obj = obj2;
                i6 = iAbs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i5);

    protected Typeface b(Context context, InputStream inputStream) {
        File fileC = r.c(context);
        if (fileC == null) {
            return null;
        }
        try {
            if (r.b(fileC, inputStream)) {
                return Typeface.createFromFile(fileC.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileC.delete();
        }
    }

    protected f.b e(f.b[] bVarArr, int i5) {
        return (f.b) c(bVarArr, i5, new a());
    }
}
