package a;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.StrictMode;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import b1.l;
import b1.s;
import c1.k;
import com.example.sample.R;
import d3.o;
import e1.d;
import e3.u;
import g0.e;
import h0.i;
import h0.j;
import i1.h;
import i1.m;
import i1.r;
import i2.g;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m.n;
import m0.c;
import n2.b;
import v.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class a {
    public static MappedByteBuffer A(Context context, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static b D(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j4;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i4 = byteBufferDuplicate.getShort() & 65535;
        if (i4 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                j4 = -1;
                break;
            }
            int i6 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j4 = byteBufferDuplicate.getInt() & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i6) {
                break;
            }
            i5++;
        }
        if (j4 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j4 - byteBufferDuplicate.position())));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j5 = byteBufferDuplicate.getInt() & 4294967295L;
            for (int i7 = 0; i7 < j5; i7++) {
                int i8 = byteBufferDuplicate.getInt();
                long j6 = byteBufferDuplicate.getInt() & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i8 || 1701669481 == i8) {
                    byteBufferDuplicate.position((int) (j6 + j4));
                    b bVar = new b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f1282g = byteBufferDuplicate;
                    bVar.f1279d = iPosition;
                    int i9 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f1280e = i9;
                    bVar.f1281f = ((ByteBuffer) bVar.f1282g).getShort(i9);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static List E(Resources resources, int i4) throws Resources.NotFoundException {
        if (i4 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i4);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i5 = 0; i5 < typedArrayObtainTypedArray.length(); i5++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i5, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i4);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final void H(m mVar, g gVar) {
        Object objG = mVar.k().f1665d.g(r.f1709g);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            throw new ClassCastException();
        }
        m mVarL = mVar.l();
        if (mVarL == null) {
            return;
        }
        Object objG2 = mVarL.k().f1665d.g(r.f1707e);
        if (objG2 == null) {
            objG2 = null;
        }
        if (objG2 != null) {
            Object objG3 = mVarL.k().f1665d.g(r.f1708f);
            if ((objG3 != null ? objG3 : null) != null) {
                throw new ClassCastException();
            }
            if (mVar.k().f1665d.c(r.E)) {
                ArrayList arrayList = new ArrayList();
                List listI = mVarL.i((4 & 1) != 0 ? !mVarL.f1672b : false, (4 & 2) == 0);
                int size = listI.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    m mVar2 = (m) listI.get(i5);
                    if (mVar2.k().f1665d.c(r.E)) {
                        arrayList.add(mVar2);
                        if (mVar2.f1673c.s() < mVar.f1673c.s()) {
                            i4++;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                boolean zH = h(arrayList);
                int i6 = zH ? 0 : i4;
                int i7 = zH ? i4 : 0;
                Object objG4 = mVar.k().f1665d.g(r.E);
                if (objG4 == null) {
                    objG4 = Boolean.FALSE;
                }
                gVar.f1749a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, 1, i7, 1, false, ((Boolean) objG4).booleanValue()));
            }
        }
    }

    public static void I(Window window) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            d.d(window);
        } else if (i4 >= 30) {
            d.c(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }

    public static final n J(c2.b bVar) {
        return new n(bVar.f973a, bVar.f974b, bVar.f975c, bVar.f976d);
    }

    public static final boolean K(Throwable th, o3.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Collection collectionAsList;
        Object objInvoke;
        p3.g.e(th, "<this>");
        Integer num = m3.a.f2243a;
        e eVar = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            p3.g.d(suppressed, "getSuppressed(...)");
            collectionAsList = Arrays.asList(suppressed);
            p3.g.d(collectionAsList, "asList(...)");
        } else {
            Method method = l3.a.f2061b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                collectionAsList = u.f1130d;
            } else {
                collectionAsList = Arrays.asList((Throwable[]) objInvoke);
                p3.g.d(collectionAsList, "asList(...)");
            }
        }
        boolean z4 = false;
        if (!collectionAsList.isEmpty()) {
            Iterator it = collectionAsList.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof e) {
                    return false;
                }
            }
        }
        try {
            List list = (List) aVar.a();
            boolean zIsEmpty = list.isEmpty();
            z4 = !zIsEmpty;
            if (!zIsEmpty) {
                eVar = new e(list);
            }
        } catch (Throwable th2) {
            eVar = th2;
        }
        if (eVar != null) {
            r3.a.g(th, eVar);
        }
        return z4;
    }

    public static final double L(long j4) {
        return ((j4 >>> 11) * 2048) + (j4 & 2047);
    }

    public static final i0.e a(String str) {
        Set setSingleton = Collections.singleton(str);
        p3.g.d(setSingleton, "singleton(...)");
        return new i0.e(setSingleton);
    }

    public static long b(float f4) {
        return (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
    }

    public static final c c(long j4, long j5) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        return new c(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat((int) (j5 >> 32)) + Float.intBitsToFloat(i4), Float.intBitsToFloat((int) (j5 & 4294967295L)) + Float.intBitsToFloat(i5));
    }

    public static final boolean d(k0.e eVar, long j4) {
        if (!eVar.f1354d.f1367q) {
            return false;
        }
        s sVar = l.p(eVar).F.f378c;
        if (!sVar.P.f1367q) {
            return false;
        }
        long jC0 = sVar.C0(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jC0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC0 & 4294967295L));
        long j5 = eVar.f1864t;
        float f4 = ((int) (j5 >> 32)) + fIntBitsToFloat;
        float f5 = ((int) (j5 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f4) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f5;
    }

    public static final Object[] e(Object[] objArr, int i4, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        e3.l.R(objArr, objArr2, 0, i4, 6);
        e3.l.P(objArr, objArr2, i4 + 2, i4, objArr.length);
        objArr2[i4] = obj;
        objArr2[i4 + 1] = obj2;
        return objArr2;
    }

    public static final Object[] f(int i4, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        e3.l.R(objArr, objArr2, 0, i4, 6);
        e3.l.P(objArr, objArr2, i4, i4 + 2, objArr.length);
        return objArr2;
    }

    public static final Object[] g(int i4, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        e3.l.R(objArr, objArr2, 0, i4, 6);
        e3.l.P(objArr, objArr2, i4, i4 + 1, objArr.length);
        return objArr2;
    }

    public static final boolean h(ArrayList arrayList) {
        List list;
        long j4;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = u.f1130d;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iS = e3.n.S(arrayList);
                int i4 = 0;
                while (i4 < iS) {
                    i4++;
                    Object obj2 = arrayList.get(i4);
                    m mVar = (m) obj2;
                    m mVar2 = (m) obj;
                    float fAbs = Math.abs(Float.intBitsToFloat((int) (mVar2.g().a() >> 32)) - Float.intBitsToFloat((int) (mVar.g().a() >> 32)));
                    float fAbs2 = Math.abs(Float.intBitsToFloat((int) (mVar2.g().a() & 4294967295L)) - Float.intBitsToFloat((int) (mVar.g().a() & 4294967295L)));
                    arrayList2.add(new m0.b((Float.floatToRawIntBits(fAbs) << 32) | (Float.floatToRawIntBits(fAbs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j4 = ((m0.b) e3.m.Z(list)).f2135a;
            } else {
                if (list.isEmpty()) {
                    y1.a.b("Empty collection can't be reduced.");
                }
                Object objZ = e3.m.Z(list);
                int iS2 = e3.n.S(list);
                if (1 <= iS2) {
                    int i5 = 1;
                    while (true) {
                        objZ = new m0.b(m0.b.c(((m0.b) objZ).f2135a, ((m0.b) list.get(i5)).f2135a));
                        if (i5 == iS2) {
                            break;
                        }
                        i5++;
                    }
                }
                j4 = ((m0.b) objZ).f2135a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j4)) >= Float.intBitsToFloat((int) (j4 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final void i(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void k(int i4, int i5) {
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
    }

    public static final void l(int i4, int i5, int i6) {
        if (i4 >= 0 && i5 <= i6) {
            if (i4 > i5) {
                throw new IllegalArgumentException(b1.c.e("fromIndex: ", i4, " > toIndex: ", i5));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i4 + ", toIndex: " + i5 + ", size: " + i6);
    }

    public static void m(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean n(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i4 = inputStream.read(bArr);
                if (i4 == -1) {
                    m(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                }
                fileOutputStream.write(bArr, 0, i4);
            }
        } catch (IOException e5) {
            e = e5;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            m(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            m(fileOutputStream2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static Handler o(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return d2.a.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e5) {
            e = e5;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e6) {
            e = e6;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static void p(j0.c cVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        i1.n nVar;
        m mVar;
        o3.c cVar2;
        int size = longSparseArray.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            long jKeyAt = longSparseArray.keyAt(i5);
            ViewTranslationResponse viewTranslationResponseI = k.i(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseI != null && (value = viewTranslationResponseI.getValue("android:text")) != null && (text = value.getText()) != null && (nVar = (i1.n) cVar.g().b((int) jKeyAt)) != null && (mVar = nVar.f1678a) != null) {
                Object objG = mVar.f1674d.f1665d.g(h.f1648j);
                if (objG == null) {
                    objG = null;
                }
                i1.a aVar = (i1.a) objG;
                if (aVar != null && (cVar2 = (o3.c) aVar.f1631b) != null) {
                }
            }
        }
    }

    public static e1.a q(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new e1.a(e1.c.a(view));
        }
        return null;
    }

    public static final String[] r(i0.m mVar) {
        p3.g.c(mVar, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType");
        return (String[]) ((i0.e) mVar).f1622b.toArray(new String[0]);
    }

    public static final Class s(p3.d dVar) {
        Class clsA = dVar.a();
        p3.g.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class t(t3.b bVar) {
        p3.g.e(bVar, "<this>");
        Class clsA = ((p3.c) bVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static final ViewParent u(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final int v(int i4, int i5) {
        return (i4 >> i5) & 31;
    }

    public static d3.e w(o3.a aVar) {
        o oVar = new o();
        oVar.f1060d = aVar;
        oVar.f1061e = d3.m.f1058a;
        return oVar;
    }

    public static d3.l x(o3.a aVar) {
        p3.g.e(aVar, "initializer");
        return new d3.l(aVar);
    }

    public static int y(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        if (i4 < 1073741824) {
            return (int) ((i4 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final h0.m z(q qVar, h0.m mVar) {
        if (mVar.a(i.f1352e)) {
            return mVar;
        }
        qVar.Q(1219399079, null, 0, null);
        h0.m mVar2 = (h0.m) mVar.b(j.f1353a, new c1.a(2, qVar));
        qVar.n(false);
        return mVar2;
    }

    public abstract void B(Throwable th);

    public abstract void C(i0.a aVar);

    public abstract void G(boolean z4);

    public void F(boolean z4) {
    }
}
