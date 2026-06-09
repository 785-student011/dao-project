package la.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import la.bean.ItemBean;
import la.dao.DAOException;
import la.dao.ItemDAO2;

@WebServlet("/ItemServlet2")
public class ItemServlet2 extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		try {
			// リクエストパラメータの文字コード(エンコーディング)を設定
			request.setCharacterEncoding("UTF-8");
			// パラメータの解析
			String action = request.getParameter("action");
			// モデルのDAOを生成
			ItemDAO2 dao = new ItemDAO2();
			// パラメータなしの場合は全レコード表示
			if (action == null || action.length() == 0) {
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			} 
			// addは追加
			else if ("add".equals(action)) {
				// リクエストパラメータを取得
				String name = request.getParameter("name");
				// リクエストパラメータのデータ型を変換
				String priceString = request.getParameter("price");
				int price = Integer.parseInt(priceString);
				//ItemDAO.addItemメソッドを呼び出して実行
				dao.addItem(name, price); // 戻り値を再利用しない場合は戻り値を受け取る必要はない
				// 追加後、全レコード表示
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			}
			// sortはソート
			else if (action.equals("sort")) {
				String key = request.getParameter("key");
				List<ItemBean> list;
				if(key.equals("price_asc")) {
					list = dao.sortPrice(true);
				} else {
					list = dao.sortPrice(false);
				}
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			}
			// searchは検索
			else if (action.equals("search")) {
				
				String searchName = request.getParameter("searchName");
				int minPrice = 0;
				int maxPrice = 0;
				
				
				
				try {
					String minPriceString = request.getParameter("minPrice");
					minPrice = Integer.parseInt(minPriceString);
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
				
				try {
					String maxPriceString = request.getParameter("maxPrice");
					maxPrice = Integer.parseInt(maxPriceString);
				} catch (NumberFormatException e) {
					e.printStackTrace();
				}
					
					List<ItemBean>list = dao.findByMaxPrice(maxPrice);
					list = dao.findByPrice(searchName, minPrice, maxPrice);
					// Listをリクエストスコープに入れてJSPへフォーワードする
					request.setAttribute("items", list);
					gotoPage(request, response, "/showItem2.jsp");
			}
			// deleteは削除
			else if (action.equals("delete")) {
				// リクエストパラメータの取得
				int code = Integer.parseInt(request.getParameter("code"));
				// ItemDAO.deleteByPrimaryKey
				dao.deleteByPrimaryKey(code);
				// 削除後、全レコード表示
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			}
				
			else if (action.equals("change")) {
				
				String cordString = request.getParameter("code");
				String priceString = request.getParameter("price");
				int code = Integer.parseInt(cordString);
				int price = Integer.parseInt(priceString);
					
				dao.changeByPrice(code, price);
				
				List<ItemBean> list = dao.findAll();
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
				
				
			} else {
				request.setAttribute("message", "正しく操作してください。");
				gotoPage(request, response, "/errInternal.jsp");
			}
		} catch (DAOException e) {
			e.printStackTrace();
			request.setAttribute("message", "内部エラーが発生しました。");
			gotoPage(request, response, "/errInternal.jsp");
			
			
		}
	}
	private void gotoPage(HttpServletRequest request,
			HttpServletResponse response, String page) throws ServletException,
			IOException {
		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}