package i;

import androidx.lifecycle.t0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final int f1571a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f1572b;

    /* renamed from: c, reason: collision with root package name */
    public final a2.b f1573c;

    /* renamed from: d, reason: collision with root package name */
    public int f1574d;

    /* renamed from: e, reason: collision with root package name */
    public int f1575e;

    /* renamed from: f, reason: collision with root package name */
    public int f1576f;

    public r(int i4) {
        this.f1571a = i4;
        if (i4 <= 0) {
            j.a.c("maxSize <= 0");
            throw null;
        }
        this.f1572b = new t0(1);
        this.f1573c = new a2.b(11);
    }

    public final Object a(Object obj) {
        p3.g.e(obj, "key");
        synchronized (this.f1573c) {
            t0 t0Var = this.f1572b;
            t0Var.getClass();
            Object obj2 = t0Var.f229a.get(obj);
            if (obj2 != null) {
                this.f1575e++;
                return obj2;
            }
            this.f1576f++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b6, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            p3.g.e(r6, r0)
            a2.b r0 = r5.f1573c
            monitor-enter(r0)
            int r1 = r5.f1574d     // Catch: java.lang.Throwable -> L22
            int r1 = r1 + 1
            r5.f1574d = r1     // Catch: java.lang.Throwable -> L22
            androidx.lifecycle.t0 r1 = r5.f1572b     // Catch: java.lang.Throwable -> L22
            r1.getClass()     // Catch: java.lang.Throwable -> L22
            java.util.LinkedHashMap r1 = r1.f229a     // Catch: java.lang.Throwable -> L22
            java.lang.Object r6 = r1.put(r6, r7)     // Catch: java.lang.Throwable -> L22
            if (r6 == 0) goto L25
            int r7 = r5.f1574d     // Catch: java.lang.Throwable -> L22
            int r7 = r7 + (-1)
            r5.f1574d = r7     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r6 = move-exception
            goto Lb9
        L25:
            monitor-exit(r0)
            int r7 = r5.f1571a
        L28:
            a2.b r0 = r5.f1573c
            monitor-enter(r0)
            int r1 = r5.f1574d     // Catch: java.lang.Throwable -> L3e
            if (r1 < 0) goto Laf
            androidx.lifecycle.t0 r1 = r5.f1572b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f229a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L41
            int r1 = r5.f1574d     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto Laf
            goto L41
        L3e:
            r6 = move-exception
            goto Lb7
        L41:
            int r1 = r5.f1574d     // Catch: java.lang.Throwable -> L3e
            if (r1 <= r7) goto Lad
            androidx.lifecycle.t0 r1 = r5.f1572b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f229a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L50
            goto Lad
        L50:
            androidx.lifecycle.t0 r1 = r5.f1572b     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.f229a     // Catch: java.lang.Throwable -> L3e
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = "<get-entries>(...)"
            p3.g.d(r1, r2)     // Catch: java.lang.Throwable -> L3e
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L3e
            boolean r2 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L3e
            r3 = 0
            if (r2 == 0) goto L73
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L3e
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r2 == 0) goto L6d
            goto L82
        L6d:
            r2 = 0
            java.lang.Object r3 = r1.get(r2)     // Catch: java.lang.Throwable -> L3e
            goto L82
        L73:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3e
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3e
            if (r2 != 0) goto L7e
            goto L82
        L7e:
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L3e
        L82:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L3e
            if (r3 != 0) goto L88
            monitor-exit(r0)
            return r6
        L88:
            java.lang.Object r1 = r3.getKey()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r2 = r3.getValue()     // Catch: java.lang.Throwable -> L3e
            androidx.lifecycle.t0 r3 = r5.f1572b     // Catch: java.lang.Throwable -> L3e
            r3.getClass()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r4 = "key"
            p3.g.e(r1, r4)     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r3 = r3.f229a     // Catch: java.lang.Throwable -> L3e
            r3.remove(r1)     // Catch: java.lang.Throwable -> L3e
            int r1 = r5.f1574d     // Catch: java.lang.Throwable -> L3e
            java.lang.String r3 = "value"
            p3.g.e(r2, r3)     // Catch: java.lang.Throwable -> L3e
            int r1 = r1 + (-1)
            r5.f1574d = r1     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            goto L28
        Lad:
            monitor-exit(r0)
            return r6
        Laf:
            java.lang.String r6 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3e
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L3e
            throw r7     // Catch: java.lang.Throwable -> L3e
        Lb7:
            monitor-exit(r0)
            throw r6
        Lb9:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: i.r.b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final String toString() {
        String str;
        synchronized (this.f1573c) {
            try {
                int i4 = this.f1575e;
                int i5 = this.f1576f + i4;
                str = "LruCache[maxSize=" + this.f1571a + ",hits=" + this.f1575e + ",misses=" + this.f1576f + ",hitRate=" + (i5 != 0 ? (i4 * 100) / i5 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
