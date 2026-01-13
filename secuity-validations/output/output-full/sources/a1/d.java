package a1;

import android.content.Context;
import android.graphics.Region;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import b1.a2;
import b1.d1;
import b1.k0;
import c1.w;
import i.f0;
import i.p;
import i.q;
import i.x;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m2.h;
import m2.i;
import m2.j;
import s1.g;
import s1.k;
import u2.e;
import v.h1;
import v.n2;
import v.u;
import v.y;
import v0.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements e0.b, i, e, z3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36d;

    /* renamed from: e, reason: collision with root package name */
    public Object f37e;

    public /* synthetic */ d(int i4, Object obj) {
        this.f36d = i4;
        this.f37e = obj;
    }

    @Override // m2.i
    public void b(final a.a aVar) {
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new m2.a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: m2.l
            @Override // java.lang.Runnable
            public final void run() {
                a1.d dVar = this.f2207d;
                a.a aVar2 = aVar;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                try {
                    s sVarM = r3.a.m((Context) dVar.f37e);
                    if (sVarM == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    r rVar = (r) sVarM.f2227a;
                    synchronized (rVar.f2221g) {
                        rVar.f2223i = threadPoolExecutor2;
                    }
                    sVarM.f2227a.b(new m(aVar2, threadPoolExecutor2));
                } catch (Throwable th) {
                    aVar2.B(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v4, types: [j3.i, o3.e] */
    @Override // z3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(z3.f r6, h3.d r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z3.a
            if (r0 == 0) goto L13
            r0 = r7
            z3.a r0 = (z3.a) r0
            int r1 = r0.f3990j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3990j = r1
            goto L18
        L13:
            z3.a r0 = new z3.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f3988h
            int r1 = r0.f3990j
            d3.n r2 = d3.n.f1059a
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2b
            a4.s r6 = r0.f3987g
            r3.a.M(r7)     // Catch: java.lang.Throwable -> L29
            goto L56
        L29:
            r7 = move-exception
            goto L60
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            r3.a.M(r7)
            a4.s r7 = new a4.s
            h3.i r1 = r0.f1845e
            p3.g.b(r1)
            r7.<init>(r6, r1)
            r0.f3987g = r7     // Catch: java.lang.Throwable -> L5e
            r0.f3990j = r3     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r5.f37e     // Catch: java.lang.Throwable -> L5e
            j3.i r6 = (j3.i) r6     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r6 = r6.g(r7, r0)     // Catch: java.lang.Throwable -> L5e
            i3.a r0 = i3.a.f1753d
            if (r6 != r0) goto L51
            goto L52
        L51:
            r6 = r2
        L52:
            if (r6 != r0) goto L55
            return r0
        L55:
            r6 = r7
        L56:
            r6.m()
            return r2
        L5a:
            r4 = r7
            r7 = r6
            r6 = r4
            goto L60
        L5e:
            r6 = move-exception
            goto L5a
        L60:
            r6.m()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.d.c(z3.f, h3.d):java.lang.Object");
    }

    @Override // u2.e
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // u2.e
    public void e(int i4, Object obj) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f37e).setResultCode(i4);
    }

    public void f(k0 k0Var) {
        if (!k0Var.F()) {
            y0.a.b("DepthSortedSet.add called on an unattached node");
        }
        ((a2) this.f37e).add(k0Var);
    }

    public void g() {
        ((u) this.f37e).getClass();
    }

    public n2 h() {
        j jVarA = j.a();
        if (jVarA.b() == 1) {
            return new k(true);
        }
        h1 h1VarK = y.k(Boolean.FALSE);
        g gVar = new g(h1VarK, this);
        jVarA.f2197a.writeLock().lock();
        try {
            if (jVarA.f2199c == 1 || jVarA.f2199c == 2) {
                jVarA.f2200d.post(new h(Arrays.asList(gVar), jVarA.f2199c, null));
            } else {
                jVarA.f2198b.add(gVar);
            }
            jVarA.f2197a.writeLock().unlock();
            return h1VarK;
        } catch (Throwable th) {
            jVarA.f2197a.writeLock().unlock();
            throw th;
        }
    }

    public void i(View view, int i4, boolean z4) {
        if (Build.VERSION.SDK_INT >= 27) {
            ((AutofillManager) this.f37e).notifyViewVisibilityChanged(view, i4, z4);
        }
    }

    public d1 j(d1 d1Var, w wVar) {
        Object obj;
        int i4;
        long jD;
        long j4;
        boolean z4;
        Object obj2 = q.f1566a;
        p pVar = (p) this.f37e;
        List list = (List) d1Var.f334e;
        p pVar2 = new p(list.size());
        int size = list.size();
        int i5 = 0;
        while (i5 < size) {
            l lVar = (l) list.get(i5);
            long j5 = lVar.f3501a;
            int iB = j.a.b(pVar.f1560e, pVar.f1562g, j5);
            if (iB < 0 || (obj = pVar.f1561f[iB]) == obj2) {
                obj = null;
            }
            v0.k kVar = (v0.k) obj;
            if (kVar == null) {
                i4 = i5;
                j4 = lVar.f3502b;
                jD = lVar.f3504d;
                z4 = false;
            } else {
                long j6 = kVar.f3498a;
                boolean z5 = kVar.f3500c;
                i4 = i5;
                jD = wVar.D(kVar.f3499b);
                j4 = j6;
                z4 = z5;
            }
            long j7 = lVar.f3501a;
            List list2 = list;
            int i6 = size;
            pVar2.b(j7, new v0.j(j7, lVar.f3502b, lVar.f3504d, lVar.f3505e, lVar.f3506f, j4, jD, z4, lVar.f3507g, lVar.f3509i, lVar.f3510j, lVar.f3511k));
            boolean z6 = lVar.f3505e;
            if (z6) {
                pVar.b(j5, new v0.k(lVar.f3502b, lVar.f3503c, z6));
            } else {
                int iB2 = j.a.b(pVar.f1560e, pVar.f1562g, j5);
                if (iB2 >= 0) {
                    Object[] objArr = pVar.f1561f;
                    if (objArr[iB2] != obj2) {
                        objArr[iB2] = obj2;
                        pVar.f1559d = true;
                    }
                }
            }
            i5 = i4 + 1;
            list = list2;
            size = i6;
        }
        return new d1(11, pVar2, d1Var);
    }

    public boolean k(k0 k0Var) {
        if (!k0Var.F()) {
            y0.a.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((a2) this.f37e).remove(k0Var);
    }

    public String toString() {
        switch (this.f36d) {
            case 2:
                return ((a2) this.f37e).toString();
            default:
                return super.toString();
        }
    }

    public d(int i4) {
        this.f36d = i4;
        switch (i4) {
            case 6:
                this.f37e = new CopyOnWriteArrayList();
                new HashMap();
                break;
            case 8:
                this.f37e = new Region();
                break;
            case 11:
                this.f37e = Build.VERSION.SDK_INT >= 28 ? new a2.b(22) : new a2.b(23);
                break;
            case 13:
                break;
            case 17:
                this.f37e = new p(10);
                break;
            default:
                this.f37e = new a2(b1.l.f438a);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(o3.a aVar) {
        this.f36d = 0;
        this.f37e = (p3.h) aVar;
    }

    public d(LinkedHashMap linkedHashMap) {
        f0 f0Var;
        this.f36d = 3;
        if (linkedHashMap == null || linkedHashMap.isEmpty()) {
            f0Var = null;
        } else {
            f0Var = new f0(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                f0Var.l(entry.getKey(), entry.getValue());
            }
        }
        this.f37e = f0Var;
    }

    public d(long[] jArr) {
        x xVar;
        this.f36d = 5;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            xVar = new x(jArrCopyOf.length);
            int i4 = xVar.f1596b;
            if (i4 >= 0) {
                if (jArrCopyOf.length != 0) {
                    int length = jArrCopyOf.length + i4;
                    long[] jArr2 = xVar.f1595a;
                    if (jArr2.length < length) {
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        p3.g.d(jArrCopyOf2, "copyOf(...)");
                        xVar.f1595a = jArrCopyOf2;
                    }
                    long[] jArr3 = xVar.f1595a;
                    int i5 = xVar.f1596b;
                    if (i4 != i5) {
                        e3.l.O(jArr3, jArr3, jArrCopyOf.length + i4, i4, i5);
                    }
                    e3.l.O(jArrCopyOf, jArr3, i4, 0, jArrCopyOf.length);
                    xVar.f1596b += jArrCopyOf.length;
                }
            } else {
                j.a.d("");
                throw null;
            }
        } else {
            xVar = new x(16);
        }
        this.f37e = xVar;
    }

    public d(Context context) {
        this.f36d = 10;
        this.f37e = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(o3.e eVar) {
        this.f36d = 18;
        this.f37e = (j3.i) eVar;
    }
}
