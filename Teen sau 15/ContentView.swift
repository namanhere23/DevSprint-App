
import SwiftUI
import UIKit

struct ContentView: View {
    
    @State private var showUserPopup = false
    @State private var name = ""
    @State private var age: Int?
    @State private var goToGame = false
    
    var body: some View {
        NavigationStack {
            ZStack {
                
                Image("Image")
                    .resizable()
                    .scaledToFill()
                    .ignoresSafeArea()
                
                VStack(spacing: 50) {
                    
                    Image("hehe")
                        .resizable()
                        .scaledToFill()
                        .frame(width: 150, height: 150)
                        .clipShape(Circle())
                        .shadow(color: Color(#colorLiteral(red: 0.7758647799, green: 0.9381300807, blue: 0.2157115638, alpha: 1)), radius: 30)
                        .padding(.top, 60)
                    
                    VStack {
                        Button(action: loginUser) {
                            Text("START")
                                .font(.headline)
                                .frame(maxWidth: .infinity)
                                .padding()
                                .background( Color(#colorLiteral(red: 0.7758647799, green: 0.9381300807, blue: 0.2157115638, alpha: 1)))
                                .foregroundColor(.black)
                                .cornerRadius(15)
                        }
                    }
                    .frame(width: 320, height: 90)
                    .padding()
                    .background(
                        RoundedRectangle(cornerRadius: 25)
                            .fill(Color.black)
                    )
                    Image("bd")
                                           .resizable()
                                           .scaledToFill()
                                           .frame(width: 250, height: 150)
                                           .padding(.top, 80)
                                           .clipShape(Rectangle())
                                       

                    Spacer()
                }
                
                // Popup
                if showUserPopup {
                    ZStack {
                        Color.black.opacity(0.6).ignoresSafeArea()
                        
                        VStack(spacing: 20) {
                            
                            Text("Your Fake Identity 👀")
                                .foregroundColor(.white)
                            
                            Text(name)
                                .font(.title)
                                .foregroundColor(.green)
                            
                            if let age = age {
                                Text("Age: \(age)")
                                    .foregroundColor(.white)
                            }
                            
                            Button("Predict Age") {
                                fetchAge()
                            }
                            .padding()
                            .background(Color.green)
                            .foregroundColor(.black)
                            .cornerRadius(10)
                            
                            Button("Continue 😈") {
                                showUserPopup = false
                                goToGame = true
                            }
                            .foregroundColor(.green)
                        }
                        .padding()
                        .background(Color.black)
                        .cornerRadius(20)
                    }
                }
                
                // Navigation trigger
                NavigationLink(
                    destination: ContentView2(firstName: name.components(separatedBy: " ").first ?? ""),
                    isActive: $goToGame
                ) { EmptyView() }
            }
        }
    }
    
    // API Calls
    func loginUser() {
        fetchRandomUser()
    }
    
    func fetchRandomUser() {
        let url = URL(string: "https://randomuser.me/api/")!
        
        URLSession.shared.dataTask(with: url) { data, _, _ in
            if let data = data {
                let decoded = try? JSONDecoder().decode(RandomUserResponse.self, from: data)
                
                DispatchQueue.main.async {
                    let user = decoded?.results.first
                    name = "\(user?.name.first ?? "") \(user?.name.last ?? "")"
                    showUserPopup = true
                }
            }
        }.resume()
    }
    
    func fetchAge() {
        let first = name.components(separatedBy: " ").first ?? ""
        let url = URL(string: "https://api.agify.io?name=\(first)")!
        
        URLSession.shared.dataTask(with: url) { data, _, _ in
            if let data = data {
                let decoded = try? JSONDecoder().decode(AgeResponse.self, from: data)
                
                DispatchQueue.main.async {
                    age = decoded?.age
                }
            }
        }.resume()
    }
}

// Models
struct RandomUserResponse: Codable {
    let results: [User]
}

struct User: Codable {
    let name: Name
}

struct Name: Codable {
    let first: String
    let last: String
}

struct AgeResponse: Codable {
    let age: Int?
}

#Preview {
    ContentView()
}
