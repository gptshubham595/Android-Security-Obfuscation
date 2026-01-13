package b4;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w3.c1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final u f589a = new u("CLOSED", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final u f590b = new u("UNDEFINED", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final u f591c = new u("REUSABLE_CLAIMED", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final u f592d = new u("NO_THREAD_ELEMENTS", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final a4.r f593e = new a4.r(1);

    /* renamed from: f, reason: collision with root package name */
    public static final a4.r f594f = new a4.r(2);

    /* renamed from: g, reason: collision with root package name */
    public static final a4.r f595g = new a4.r(3);

    public static final void a(int i4) {
        if (i4 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i4).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [b4.s, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [b4.s] */
    public static final Object b(long j4, y3.k kVar) {
        y3.d dVar = y3.d.f3791l;
        while (true) {
            long j5 = kVar.f632c;
            if (j5 >= j4 && !kVar.c()) {
                return kVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f596a;
            Object obj = atomicReferenceFieldUpdater.get(kVar);
            u uVar = f589a;
            if (obj == uVar) {
                return uVar;
            }
            ?? r4 = (s) ((b) obj);
            if (r4 != 0) {
                kVar = r4;
            } else {
                ?? r12 = (s) dVar.g(Long.valueOf(j5 + 1), kVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(kVar, null, r12)) {
                        if (kVar.c()) {
                            kVar.d();
                        }
                        kVar = r12;
                    } else if (atomicReferenceFieldUpdater.get(kVar) != null) {
                        break;
                    }
                }
            }
        }
    }

    public static final s c(Object obj) {
        if (obj != f589a) {
            return (s) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(h3.i iVar, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable runtimeException;
        Iterator it = d.f599a.iterator();
        while (it.hasNext()) {
            try {
                ((w3.r) it.next()).f(iVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    r3.a.g(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            r3.a.g(th, new e(iVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f589a;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(h3.i iVar, Object obj) {
        if (obj == f592d) {
            return;
        }
        if (!(obj instanceof x)) {
            Object objS = iVar.s(null, f594f);
            p3.g.c(objS, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            b1.c.i(objS);
            throw null;
        }
        x xVar = (x) obj;
        c1[] c1VarArr = xVar.f640b;
        int length = c1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        c1 c1Var = c1VarArr[length];
        p3.g.b(null);
        Object obj2 = xVar.f639a[length];
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[Catch: all -> 0x0069, DONT_GENERATE, TryCatch #2 {all -> 0x0069, blocks: (B:16:0x0049, B:18:0x0057, B:20:0x005d, B:33:0x008d, B:23:0x006b, B:25:0x0079, B:30:0x0084, B:32:0x008a, B:38:0x009a, B:41:0x00a3, B:40:0x00a0, B:28:0x007f), top: B:54:0x0049, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(h3.d r9, java.lang.Object r10) {
        /*
            boolean r0 = r9 instanceof b4.f
            if (r0 == 0) goto Lae
            b4.f r9 = (b4.f) r9
            w3.p r0 = r9.f602g
            j3.c r1 = r9.f603h
            java.lang.Throwable r2 = d3.k.a(r10)
            if (r2 != 0) goto L12
            r3 = r10
            goto L18
        L12:
            w3.m r3 = new w3.m
            r4 = 0
            r3.<init>(r2, r4)
        L18:
            h3.i r2 = r1.j()
            boolean r2 = r0.j(r2)
            r4 = 1
            if (r2 == 0) goto L2f
            r9.f604i = r3
            r9.f3733f = r4
            h3.i r10 = r1.j()
            r0.i(r10, r9)
            return
        L2f:
            w3.h0 r0 = w3.d1.a()
            long r5 = r0.f3675f
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L46
            r9.f604i = r3
            r9.f3733f = r4
            r0.n(r9)
            goto La8
        L46:
            r0.v(r4)
            h3.i r2 = r1.j()     // Catch: java.lang.Throwable -> L69
            w3.q r3 = w3.q.f3700e     // Catch: java.lang.Throwable -> L69
            h3.g r2 = r2.c(r3)     // Catch: java.lang.Throwable -> L69
            w3.n0 r2 = (w3.n0) r2     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L6b
            boolean r3 = r2.b()     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L6b
            java.util.concurrent.CancellationException r10 = r2.g()     // Catch: java.lang.Throwable -> L69
            d3.j r10 = r3.a.o(r10)     // Catch: java.lang.Throwable -> L69
            r9.n(r10)     // Catch: java.lang.Throwable -> L69
            goto L8d
        L69:
            r10 = move-exception
            goto La4
        L6b:
            java.lang.Object r2 = r9.f605j     // Catch: java.lang.Throwable -> L69
            h3.i r3 = r1.j()     // Catch: java.lang.Throwable -> L69
            java.lang.Object r2 = l(r3, r2)     // Catch: java.lang.Throwable -> L69
            b4.u r5 = b4.a.f592d     // Catch: java.lang.Throwable -> L69
            if (r2 == r5) goto L7e
            w3.g1 r5 = w3.u.n(r1, r3, r2)     // Catch: java.lang.Throwable -> L69
            goto L7f
        L7e:
            r5 = 0
        L7f:
            r1.n(r10)     // Catch: java.lang.Throwable -> L97
            if (r5 == 0) goto L8a
            boolean r10 = r5.b0()     // Catch: java.lang.Throwable -> L69
            if (r10 == 0) goto L8d
        L8a:
            g(r3, r2)     // Catch: java.lang.Throwable -> L69
        L8d:
            boolean r10 = r0.x()     // Catch: java.lang.Throwable -> L69
            if (r10 != 0) goto L8d
        L93:
            r0.m(r4)
            goto La8
        L97:
            r10 = move-exception
            if (r5 == 0) goto La0
            boolean r1 = r5.b0()     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto La3
        La0:
            g(r3, r2)     // Catch: java.lang.Throwable -> L69
        La3:
            throw r10     // Catch: java.lang.Throwable -> L69
        La4:
            r9.g(r10)     // Catch: java.lang.Throwable -> La9
            goto L93
        La8:
            return
        La9:
            r9 = move-exception
            r0.m(r4)
            throw r9
        Lae:
            r9.n(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.a.h(h3.d, java.lang.Object):void");
    }

    public static final long i(String str, long j4, long j5, long j6) {
        String property;
        boolean z4;
        String str2;
        Long lValueOf;
        int i4 = v.f636a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j4;
        }
        o.d.h(10);
        int length = property.length();
        if (length == 0) {
            str2 = property;
            lValueOf = null;
            break;
        }
        int i5 = 0;
        char cCharAt = property.charAt(0);
        long j7 = -9223372036854775807L;
        if (p3.g.f(cCharAt, 48) < 0) {
            z4 = true;
            if (length != 1) {
                if (cCharAt == '+') {
                    z4 = false;
                    i5 = 1;
                } else if (cCharAt == '-') {
                    j7 = Long.MIN_VALUE;
                    i5 = 1;
                }
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        z4 = false;
        long j8 = 0;
        long j9 = -256204778801521550L;
        while (i5 < length) {
            int iDigit = Character.digit((int) property.charAt(i5), 10);
            if (iDigit >= 0) {
                if (j8 >= j9) {
                    str2 = property;
                } else if (j9 == -256204778801521550L) {
                    str2 = property;
                    j9 = j7 / 10;
                    if (j8 < j9) {
                    }
                    lValueOf = null;
                    break;
                }
                long j10 = j8 * 10;
                long j11 = iDigit;
                if (j10 < j7 + j11) {
                    lValueOf = null;
                    break;
                }
                j8 = j10 - j11;
                i5++;
                property = str2;
            }
            str2 = property;
            lValueOf = null;
            break;
        }
        str2 = property;
        lValueOf = z4 ? Long.valueOf(j8) : Long.valueOf(-j8);
        if (lValueOf == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long jLongValue = lValueOf.longValue();
        if (j5 <= jLongValue && jLongValue <= j6) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int j(int i4, int i5, String str) {
        return (int) i(str, i4, 1, (i5 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object k(h3.i iVar) {
        Object objS = iVar.s(0, f593e);
        p3.g.b(objS);
        return objS;
    }

    public static final Object l(h3.i iVar, Object obj) {
        if (obj == null) {
            obj = k(iVar);
        }
        if (obj == 0) {
            return f592d;
        }
        if (obj instanceof Integer) {
            return iVar.s(new x(((Number) obj).intValue(), iVar), f595g);
        }
        b1.c.i(obj);
        throw null;
    }
}
